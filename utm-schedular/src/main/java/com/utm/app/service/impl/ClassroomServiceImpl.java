package com.utm.app.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.ClassroomRequestDto;
import com.utm.app.model.Classroom;
import com.utm.app.model.User;
import com.utm.app.repository.ClassroomRepository;
import com.utm.app.service.IClassroomService;
import com.utm.app.service.IUserService;

@Service
public class ClassroomServiceImpl implements IClassroomService{
	
	@Autowired
	private IUserService userService;
	
	@Autowired
	private ClassroomRepository classroomRepository;

	@Override
	public void addClassroom(ClassroomRequestDto requestDto, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 0) {
				Classroom classroom = new Classroom();
				classroom.setName(requestDto.getName());
				classroom.setCapacity(requestDto.getCapacity());
				save(classroom);
				apiResponseDtoBuilder.withStatus(HttpStatus.OK).withMessage(Constants.CLASSROOM_ADD_SUCCESS);
			}
			else {
				apiResponseDtoBuilder.withStatus(HttpStatus.UNAUTHORIZED).withMessage(Constants.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR).withMessage(Constants.SOMETHING_WENT_WRONG);
		}
	}

	private void save(Classroom classroom) {
		classroomRepository.save(classroom);
	}

	@Override
	public void getClassroomById(Long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			Optional<Classroom> classroom = classroomRepository.findById(id);
			if(classroom.isPresent()) {
				apiResponseDtoBuilder.withStatus(HttpStatus.OK).withMessage(Constants.CLASSROOM_INFO).withData(classroom.get());
			}else {
				apiResponseDtoBuilder.withStatus(HttpStatus.NOT_FOUND).withMessage(Constants.CLASSROOM_NOT_FOUND);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR).withMessage(Constants.SOMETHING_WENT_WRONG);
		}
	}

	@Override
	public void getClassrooms(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			List<Classroom> classrooms = classroomRepository.findAll();
			apiResponseDtoBuilder.withStatus(HttpStatus.OK).withMessage(Constants.CLASSROOM_INFO).withData(classrooms);
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR).withMessage(Constants.SOMETHING_WENT_WRONG);
		}
	}

	@Override
	public void updateClassroomById(Long id, ClassroomRequestDto requestDto,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 0) {
				Optional<Classroom> classroom = classroomRepository.findById(id);
				if(classroom.isPresent()) {
					classroom.get().setName(requestDto.getName());
					classroom.get().setCapacity(requestDto.getCapacity());
					save(classroom.get());
					apiResponseDtoBuilder.withStatus(HttpStatus.OK).withMessage(Constants.CLASSROOM_UPDATE_SUCCESS);
				}else {
					apiResponseDtoBuilder.withStatus(HttpStatus.NOT_FOUND).withMessage(Constants.CLASSROOM_NOT_FOUND);
				}
			}
			else {
				apiResponseDtoBuilder.withStatus(HttpStatus.UNAUTHORIZED).withMessage(Constants.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withStatus(HttpStatus.INTERNAL_SERVER_ERROR).withMessage(Constants.SOMETHING_WENT_WRONG);
		}
	}
	
}
