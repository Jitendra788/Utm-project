package com.utm.app.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.model.Course;
import com.utm.app.repository.custom.CourseRepositoryCustom;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long>, CourseRepositoryCustom{
	List<Course> findByUserId(long userId);

}
