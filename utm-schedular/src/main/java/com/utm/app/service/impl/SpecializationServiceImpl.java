package com.utm.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.model.Course;
import com.utm.app.model.Specialization;
import com.utm.app.model.User;
import com.utm.app.repository.SpecializationRepository;
import com.utm.app.service.ICourseService;
import com.utm.app.service.ISpecializationService;
import com.utm.app.service.IUserService;

@Service
public class SpecializationServiceImpl implements ISpecializationService{

	@Autowired
	private IUserService userService;
	
	@Autowired
	private SpecializationRepository specializationRepository;
	
	@Autowired
	private ICourseService courseService;
	
	@Override
	public void addSpecialization(Long courseId, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 1) {
				Course course = courseService.findById(courseId);
				if(course == null) {
					apiResponseDtoBuilder.withMessage(Constants.COURSE_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
					return;
				}
				Specialization specialization = new Specialization();
				specialization.setLecturerId(authUser.getId());
				specialization.setSpecialization(course.getName());
				save(specialization);
				apiResponseDtoBuilder.withMessage(Constants.SPECIALIZATION_ADD_SUCCESS).withStatus(HttpStatus.OK);
			}else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}

	private void save(Specialization specialization) {
		specializationRepository.save(specialization);
	}

	@Override
	public void getSpecializations(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 1 || authUser.getRole() == 0) {
				List<Specialization> specializations = specializationRepository.findByLecturerId(authUser.getId());
				apiResponseDtoBuilder.withData(specializations).withMessage(Constants.SPECIALIZATION_INFO).withStatus(HttpStatus.OK);
			}else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}

	@Override
	public void removeSpecializationById(Long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 1) {
				specializationRepository.deleteById(id);
				apiResponseDtoBuilder.withMessage(Constants.SPECIALIZATION_INFO).withStatus(HttpStatus.OK);
			}else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}

	@Override
	public void addSpecializationToLecturerId(Long courseId, Long lecturerId,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 0) {
				Course course = courseService.findById(courseId);
				if(course == null) {
					apiResponseDtoBuilder.withMessage(Constants.COURSE_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
					return;
				}
				
				User lecturer = userService.findById(lecturerId);
				if(lecturer == null || lecturer.getRole() == 2) {
					apiResponseDtoBuilder.withMessage(Constants.USER_NOT_FOUND).withStatus(HttpStatus.NOT_FOUND);
					return;
				}
				
				Specialization specialization = new Specialization();
				specialization.setLecturerId(lecturer.getId());
				specialization.setSpecialization(course.getName());
				save(specialization);
				apiResponseDtoBuilder.withMessage(Constants.SPECIALIZATION_ADD_SUCCESS).withStatus(HttpStatus.OK);
			}else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}

}
