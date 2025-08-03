package com.utm.app.repository.custom;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;

public interface CourseRepositoryCustom {

	void searchCourse(String keyword, Integer limit, Integer page, ApiResponseDtoBuilder apiResponseDtoBuilder);

}
