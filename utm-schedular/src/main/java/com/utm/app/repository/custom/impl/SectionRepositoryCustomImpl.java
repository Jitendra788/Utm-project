package com.utm.app.repository.custom.impl;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.PaginationDataDto;
import com.utm.app.dto.PaginationDto;
import com.utm.app.dto.SectionListResponseDto;
import com.utm.app.dto.UserListResponseDto;
import com.utm.app.mapper.CustomMapper;
import com.utm.app.model.Classroom;
import com.utm.app.model.Course;
import com.utm.app.model.Section;
import com.utm.app.model.User;
import com.utm.app.repository.ClassroomRepository;
import com.utm.app.repository.CourseRepository;
import com.utm.app.repository.custom.SectionRepositoryCustom;
import com.utm.app.service.IClassroomService;
import com.utm.app.service.ICourseService;
import com.utm.app.service.IUserService;
import com.utm.app.utility.Utility;

public class SectionRepositoryCustomImpl implements SectionRepositoryCustom{

	@PersistenceContext
	EntityManager entityManager;
	
	@Autowired
	private CustomMapper customMapper;
	
	@Autowired
	private IUserService userService;
	
	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private ClassroomRepository classroomRepository;
	
	@Override
	public void searchSection(String keyword, Integer limit, Integer page, ApiResponseDtoBuilder apiResponseDtoBuilder) {

		StringBuilder queryBuilder = new StringBuilder("SELECT * FROM ").append(Constants.SECTION_TABLE_NAME);
		boolean whereFlag = true;

		if (keyword != null && !keyword.isEmpty()) {
			queryBuilder.append(Utility.addWhere(whereFlag)).append(" name LIKE '%").append(keyword).append("%'")
					.append(" OR course_id LIKE '%").append(keyword).append("%'")
					.append(" OR available_space LIKE '%").append(keyword).append("%'")
					.append(" OR capacity LIKE '%").append(keyword).append("%'");
			whereFlag = false;
		}
		
		Query queryString = entityManager.createNativeQuery(queryBuilder.toString(), Section.class);

		if (page != null && page != 0 && limit != null && limit != 0) {
			// Pagination handling
			PaginationDto pagination = createPagination(queryString, page, limit);
			apiResponseDtoBuilder.withData(pagination).withMessage(Constants.SECTION_INFO).withStatus(HttpStatus.OK);
		} else {
			@SuppressWarnings("unchecked")
			List<UserListResponseDto> dataList = queryString.getResultList();
			apiResponseDtoBuilder.withData(dataList).withMessage(Constants.SECTION_INFO).withStatus(HttpStatus.OK);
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
		List<Section> dataList = paginatedQuery.getResultList();
		List<SectionListResponseDto> sectionListResponseDtos = customMapper.sectionListToSectionListResponseDto(dataList);

		for (SectionListResponseDto sectionListResponseDto : sectionListResponseDtos) {
			if(sectionListResponseDto.getLecturerId() != null) {
				User lecturer = userService.findById(sectionListResponseDto.getLecturerId());
				if(lecturer != null) {
					sectionListResponseDto.setLecturerName(lecturer.getFullName());
				}
			}
			if(sectionListResponseDto.getCourseId() != null) {
				Optional<Course> course = courseRepository.findById(sectionListResponseDto.getCourseId());
				if(course.isPresent()) {
					sectionListResponseDto.setCourseName(course.get().getName());
				}
			}
			if(sectionListResponseDto.getClassroomId() != null) {
				Optional<Classroom> classroom = classroomRepository.findById(sectionListResponseDto.getClassroomId());
				if(classroom.isPresent()) {
					sectionListResponseDto.setClassroomName(classroom.get().getName());
				}
			}
		}
		pagination.setTotalCount(totalCounts);
		pagination.setTotalPages(paginationDataDto.getTotalPages());
		pagination.setData(sectionListResponseDtos);

		return pagination;
	}
	
}
