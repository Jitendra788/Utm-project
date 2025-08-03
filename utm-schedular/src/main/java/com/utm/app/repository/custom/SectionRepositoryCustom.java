package com.utm.app.repository.custom;

import com.utm.app.dto.PaginationDto;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;

public interface SectionRepositoryCustom {

	void searchSection(String keyword, Integer limit, Integer page, ApiResponseDtoBuilder apiResponseDtoBuilder);
}
