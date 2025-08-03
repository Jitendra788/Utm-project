package com.utm.app.service;

import javax.validation.Valid;

import org.springframework.stereotype.Service;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.CourseDto;
import com.utm.app.model.Course;

@Service
public interface ICourseService {
	void addCourse(CourseDto courseDto, ApiResponseDtoBuilder apiResponseDtoBuilder);
	
	void getCourses(ApiResponseDtoBuilder apiResponseDtoBuilder);

	void save(Course course);

	ApiResponseDtoBuilder getCourseById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void changeCourseStatusByCourseId(Long courseId, ApiResponseDtoBuilder apiResponseDtoBuilder);

	ApiResponseDtoBuilder searchFilter(String keyword, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder);

	void deleteCourseById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	void updateCourse(@Valid CourseDto courseDto, long id, ApiResponseDtoBuilder apiResponseDtoBuilder);

	long count();

	void getAssignedCourses(ApiResponseDtoBuilder apiResponseDtoBuilder);

	Course findById(Long courseId);

}
