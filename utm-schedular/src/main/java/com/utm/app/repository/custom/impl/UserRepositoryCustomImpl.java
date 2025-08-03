package com.utm.app.repository.custom.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.PaginationDataDto;
import com.utm.app.dto.PaginationDto;
import com.utm.app.dto.UserFilterDto;
import com.utm.app.dto.UserListResponseDto;
import com.utm.app.dto.UserResponseDto;
import com.utm.app.mapper.CustomMapper;
import com.utm.app.model.User;
import com.utm.app.repository.custom.UserRepositoryCustom;
import com.utm.app.utility.Utility;

@Repository
public class UserRepositoryCustomImpl implements UserRepositoryCustom {

	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	private CustomMapper customMapper;

	@Override
	public void getUserListByFilterWithPagination(UserFilterDto userFilterDto, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		StringBuilder queryBuilder = new StringBuilder("SELECT * FROM ").append(Constants.USER_TABLE_NAME)
									.append(" where role != 0");

		if(userFilterDto != null) {
			if (userFilterDto.getKeyword() != null && !userFilterDto.getKeyword().isEmpty()) {
				queryBuilder.append(" AND (full_name LIKE '%").append(userFilterDto.getKeyword()).append("%'")
						.append(" OR email LIKE '%").append(userFilterDto.getKeyword()).append("%'")
						.append(" OR mobileNumber LIKE '%").append(userFilterDto.getKeyword()).append("%'")
						.append(" OR address LIKE '%").append(userFilterDto.getKeyword()).append("%')");
			}
			if(userFilterDto.getRole() != null && userFilterDto.getRole() != 0) {
				queryBuilder.append(" AND role = ").append(userFilterDto.getRole());
			}
		}
		
		Query queryString = entityManager.createNativeQuery(queryBuilder.toString(), User.class);

		if (page != null && page != 0 && limit != null && limit != 0) {
			PaginationDto pagination = createPagination(queryString, page, limit);
			apiResponseDtoBuilder.withData(pagination).withMessage(Constants.USER_INFO).withStatus(HttpStatus.OK);
		}
		else {
			apiResponseDtoBuilder.withMessage(Constants.INVALID_INPUT).withStatus(HttpStatus.BAD_REQUEST);
		}
		
	}
	
	private PaginationDto createPagination(Query queryString, Integer page, Integer limit) {
		PaginationDto pagination = new PaginationDto();
		pagination.setCurrentPage(page);
		pagination.setPerPage(limit);

		int totalCounts = queryString.getResultList().size();
		PaginationDataDto paginationDataDto = Utility.getPaginationData(totalCounts, pagination);

		Query paginatedQuery = queryString.setFirstResult(paginationDataDto.getFrom())
				.setMaxResults(paginationDataDto.getTo());

		@SuppressWarnings("unchecked")
		List<User> dataList = paginatedQuery.getResultList();
		List<UserListResponseDto> responseDtos = customMapper.userListToUserListResponseDtoList(dataList);
		pagination.setTotalCount(totalCounts);
		pagination.setTotalPages(paginationDataDto.getTotalPages());
		pagination.setData(responseDtos);

		return pagination;
	}
}
