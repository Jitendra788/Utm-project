package com.utm.app.service;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;

@Service
public interface IDashboardService {
	
	void getDashboardData(ApiResponseDtoBuilder apiResponseDtoBuilder);
}
