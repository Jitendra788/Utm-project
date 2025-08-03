package com.utm.app.service;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.ClassroomRequestDto;

@Service
public interface IClassroomService {

	void addClassroom(ClassroomRequestDto requestDto, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void getClassroomById(Long id, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void getClassrooms(ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void updateClassroomById(Long id, ClassroomRequestDto requestDto, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
}
