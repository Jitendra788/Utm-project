package com.utm.app.repository.custom.impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.PaginationDataDto;
import com.utm.app.dto.PaginationDto;
import com.utm.app.dto.UserListResponseDto;
import com.utm.app.model.Course;
import com.utm.app.model.User;
import com.utm.app.repository.custom.CourseRepositoryCustom;
import com.utm.app.service.IUserService;
import com.utm.app.utility.Utility;

public class CourseRepositoryCustomImpl implements CourseRepositoryCustom{

	@PersistenceContext
	EntityManager entityManager;
	
	@Autowired
	private IUserService userService;
	
	@Override
	public void searchCourse(String keyword, Integer limit, Integer page, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User authUser = userService.getSessionUser();
		
		StringBuilder queryBuilder = new StringBuilder("SELECT * FROM ").append(Constants.COURSE_TABLE_NAME);
		boolean whereFlag = true;
		boolean andFlag = false;

		if (keyword != null && !keyword.isEmpty()) {
			queryBuilder.append(Utility.addWhere(whereFlag)).append(" name LIKE '%").append(keyword).append("%'")
					.append(" OR code LIKE '%").append(keyword).append("%'");
			whereFlag = false;
			andFlag = true;
		}
		
		if(authUser.getRole() != 0) {
			if(andFlag) {
				queryBuilder.append(Utility.addWhere(whereFlag)).append(" AND status = 1");
			}else {
				queryBuilder.append(Utility.addWhere(whereFlag)).append("status = 1");
			}
		}
		
		Query queryString = entityManager.createNativeQuery(queryBuilder.toString(), Course.class);

		if (page != null && page != 0 && limit != null && limit != 0) {
			// Pagination handling
			PaginationDto pagination = createPagination(queryString, page, limit);
			apiResponseDtoBuilder.withData(pagination).withMessage(Constants.COURSE_INFO).withStatus(HttpStatus.OK);
		} else {
			@SuppressWarnings("unchecked")
			List<UserListResponseDto> dataList = queryString.getResultList();
			apiResponseDtoBuilder.withData(dataList).withMessage(Constants.COURSE_INFO).withStatus(HttpStatus.OK);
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
		List<Course> dataList = paginatedQuery.getResultList();

		pagination.setTotalCount(totalCounts);
		pagination.setTotalPages(paginationDataDto.getTotalPages());
		pagination.setData(dataList);

		return pagination;
	}
}
