package com.utm.app.repository.custom;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.UserFilterDto;

public interface UserRepositoryCustom {

	void getUserListByFilterWithPagination(UserFilterDto userFilterDto, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder);
}
