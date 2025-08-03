package com.utm.app.service.impl;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.UserFilterDto;
import com.utm.app.dto.UserRequestDto;
import com.utm.app.dto.UserResponseDto;
import com.utm.app.dto.UserUpdateRequestDto;
import com.utm.app.mapper.CustomMapper;
import com.utm.app.model.User;
import com.utm.app.repository.UserRepository;
import com.utm.app.repository.custom.UserRepositoryCustom;
import com.utm.app.service.IEmailService;
import com.utm.app.service.IUserService;
import com.utm.app.service.IVerificationTokenService;
import com.utm.app.utility.Utility;

@Service("userService")
public class UserServiceImpl implements IUserService, UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private CustomMapper customMapper;

	@Autowired
	private IVerificationTokenService verificationTokenService;

	@Autowired
	private IEmailService emailService;
	@Autowired
	private UserRepositoryCustom userRepositoryCustom;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(username);
		if (user == null) {
			throw new UsernameNotFoundException(Constants.INVALID_USERNAME_OR_PASSWORD);
		}
		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(),
				getAuthority());
	}

	private List<SimpleGrantedAuthority> getAuthority() {
		return Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN"));
	}

	@Override
	public void addUser(UserRequestDto userRequestDto, ApiResponseDtoBuilder apiResponseDtoBuilder,
			HttpServletRequest request) {
		if (userRepository.existsByMobileNumber(userRequestDto.getMobileNumber())) {
			apiResponseDtoBuilder.withMessage(Constants.MOBILE_NUMBER_ALREADY_EXISTS)
					.withStatus(HttpStatus.ALREADY_REPORTED);
			return;
		}
		if (userRepository.existsByEmail(userRequestDto.getEmail())) {
			apiResponseDtoBuilder.withMessage(Constants.EMAIL_ALREADY_EXISTS).withStatus(HttpStatus.ALREADY_REPORTED);
			return;
		}
		if (userRequestDto.getRole() == 1 || userRequestDto.getRole() == 2) {
			User user = customMapper.userRequestDtoToUser(userRequestDto);
			String newPasswordEncodedString = bCryptPasswordEncoder.encode(user.getPassword());
			user.setPassword(newPasswordEncodedString);
			user.setCreatedAt(new Date());
			save(user);

			apiResponseDtoBuilder.withMessage(Constants.USER_ADD_SUCCESS).withStatus(HttpStatus.OK).withData(user);
			new Thread(() -> {
				verificationTokenService.sendVerificationToken(user);
			}).start();
		} else
			apiResponseDtoBuilder.withMessage(Constants.USER_ROLE_INVALID).withStatus(HttpStatus.NOT_FOUND);

	}

	@Override
	public User findByMobileNumber(String username) {
		return userRepository.findByMobileNumber(username);
	}

	@Override
	public User findByMobileNumberOrEmail(String mobileNumber, String email) {
		return userRepository.findByMobileNumberOrEmail(mobileNumber, email);
	}

	@Override
	public void save(User user) {
		userRepository.save(user);
	}

	@Override
	public User findById(Long id) {
		Optional<User> user = userRepository.findById(id);
		return user.isPresent() ? user.get() : null;
	}

	@Override
	public User getSessionUser() {
		return Utility.getSessionUser(userRepository);
	}

	@Override
	public User findByMobileNumberOrEmailAndPassword(String username, String username2, String password) {
		return userRepository.findByMobileNumberOrEmailAndPassword(username, username2, password);
	}

	@Override
	public void sendTemporaryPassword(String email, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User user = findByEmail(email);
		if (user == null) {
			apiResponseDtoBuilder.withMessage(Constants.NO_EMAIL_EXISTS).withStatus(HttpStatus.NOT_FOUND);
			return;
		}
		String password = Utility.generateRandomPassword(8);
		String newPasswordEncodedString = bCryptPasswordEncoder.encode(password);
		user.setPassword(newPasswordEncodedString);
		save(user);
		apiResponseDtoBuilder.withMessage(Constants.SEND_DETAILS_TO_YOUR_EMAIL).withStatus(HttpStatus.OK);
		new Thread(() -> {
			String subject = "Temporary Password";
			String body = emailService.createEmailBodyForForgotPassword(user.getFullName(), password);
			emailService.sendEmail(user.getEmail(), subject, body, "", null, null);
		}).start();
	}

	@Override
	public User findByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	@Override
	public void changePassword(long userId, String oldPassword, String newPassword,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<User> user = userRepository.findById(userId);
		if (user.isPresent()) {
			try {
				if (bCryptPasswordEncoder.matches(oldPassword, user.get().getPassword())) {
					String newPasswordEncodedString = bCryptPasswordEncoder.encode(newPassword);
					user.get().setPassword(newPasswordEncodedString);
					userRepository.save(user.get());
					apiResponseDtoBuilder.withMessage(Constants.PASS_CHANGE_SUCCESSFULLY).withStatus(HttpStatus.OK);
				} else {
					apiResponseDtoBuilder.withMessage(Constants.OLD_PASSWORD_ID_WRONG)
							.withStatus(HttpStatus.BAD_REQUEST);
				}

			} catch (Exception e) {
				apiResponseDtoBuilder.withMessage("Exception in Password change : " + e.getMessage())
						.withStatus(HttpStatus.BAD_REQUEST);
			}
		} else {
			apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void isActiveUser(long id, boolean active, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<User> user = userRepository.findById(id);
		if (user.isPresent()) {
			user.get().setActive(active);
			save(user.get());
			apiResponseDtoBuilder.withMessage(active ? Constants.USER_ACTIVE_SUCCESS : Constants.USER_DEACTIVE_SUCCESS)
					.withStatus(HttpStatus.OK);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
		}

	}

	@Override
	public void updateUser(Long id, UserUpdateRequestDto userRequestDto, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<User> userDb = userRepository.findById(id);
		if (userDb.isPresent()) {
			userDb.get().setFullName(userRequestDto.getFullName());
			userDb.get().setMobileNumber(userRequestDto.getMobileNumber());
			userDb.get().setUpdatedAt(new Date());
			save(userDb.get());
			apiResponseDtoBuilder.withMessage(Constants.USER_UPDATED_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(userRequestDto);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void getUserDetailsById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<User> user = userRepository.findById(id);
		if (user.isPresent()) {
			apiResponseDtoBuilder.withMessage("success").withStatus(HttpStatus.OK).withData(user.get());
		} else {
			apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void getUserListByFilterWithPagination(UserFilterDto userFilterDto, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		userRepositoryCustom.getUserListByFilterWithPagination(userFilterDto, limit, page, apiResponseDtoBuilder);
	}

	@Override
	public long countByRole(int role) {
		return userRepository.countByRole(role);
	}

	@Override
	public void getLecturers(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			List<User> lecturers = userRepository.findByRole(1);
			List<UserResponseDto> responseDtos = customMapper.userListToUserResponseDtoList(lecturers);
			apiResponseDtoBuilder.withData(responseDtos).withMessage("Lecturer list").withStatus(HttpStatus.OK);
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR).withMessage(Constants.SOMETHING_WENT_WRONG);
		}	
	}

	@Override
	public void changeActiveStatusById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User currentUser = getSessionUser();
		Optional<User> user = userRepository.findById(id);
		if (user.isPresent()) {
			if (currentUser.getRole() == 0 || user.get().getId() == currentUser.getId()) {
				if(user.get().getActive()) {
					user.get().setActive(Boolean.FALSE);
					save(user.get());
					apiResponseDtoBuilder.withMessage(Constants.USER_ACTIVE_SUCCESS).withStatus(HttpStatus.OK);
				}else {
					user.get().setActive(Boolean.TRUE);
					save(user.get());
					apiResponseDtoBuilder.withMessage(Constants.USER_DEACTIVE_SUCCESS).withStatus(HttpStatus.OK);
				}
			} else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} else {
			apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
		}
	}

}