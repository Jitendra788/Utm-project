package com.utm.app.service;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.UserFilterDto;
import com.utm.app.dto.UserRequestDto;
import com.utm.app.dto.UserUpdateRequestDto;
import com.utm.app.model.User;

@Service
public interface IUserService {

	void addUser(UserRequestDto userRequestDto, ApiResponseDtoBuilder apiResponseDtoBuilder,
			HttpServletRequest request);

	User findByMobileNumber(String username);

	User findByMobileNumberOrEmail(String username, String username2);

	void save(User checkUser);

	User findById(Long id);

	void sendTemporaryPassword(String username, ApiResponseDtoBuilder apiResponseDtoBuilder);

	User getSessionUser();

	User findByMobileNumberOrEmailAndPassword(String username, String username2, String password);


	User findByEmail(String email);

	void changePassword(long userId, String oldPassword, String newPassword,
			ApiResponseDtoBuilder apiResponseDtoBuilder);

	void getLecturers(ApiResponseDtoBuilder apiResponseDtoBuilder);

	void isActiveUser(long id, boolean active, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void updateUser(Long id, UserUpdateRequestDto userRequestDto, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void getUserDetailsById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	long countByRole(int role);

	void changeActiveStatusById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void getUserListByFilterWithPagination(UserFilterDto userFilterDto, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder);

}
