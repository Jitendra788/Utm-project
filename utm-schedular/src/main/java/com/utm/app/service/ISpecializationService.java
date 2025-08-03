package com.utm.app.service;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;

@Service
public interface ISpecializationService {

	void addSpecialization(Long courseId, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void getSpecializations(ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void removeSpecializationById(Long id, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void addSpecializationToLecturerId(Long courseId, Long lecturerId, ApiResponseDtoBuilder apiResponseDtoBuilder);
}
