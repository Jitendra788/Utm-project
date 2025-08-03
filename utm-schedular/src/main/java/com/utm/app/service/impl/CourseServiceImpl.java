package com.utm.app.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.dto.AssignedCourseListResponseDto;
import com.utm.app.dto.CourseDto;
import com.utm.app.mapper.CustomMapper;
import com.utm.app.model.Course;
import com.utm.app.model.Section;
import com.utm.app.model.User;
import com.utm.app.repository.CourseRepository;
import com.utm.app.repository.UserRepository;
import com.utm.app.service.ICourseService;
import com.utm.app.service.ISectionService;
import com.utm.app.service.IUserService;
import com.utm.app.utility.Utility;

@Service
public class CourseServiceImpl implements ICourseService {
	@Autowired
	private CustomMapper customMapper;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CourseRepository courseRepository;
	@Autowired
	private IUserService userService;
	@Autowired
	private ISectionService sectionService;
	

	@Override
	public void addCourse(CourseDto courseDto, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User user = Utility.getSessionUser(userRepository);
		if (user.getRole() == 1 || user.getRole() == 0) {
			Course course = customMapper.courseDtoTOCourse(courseDto);
			course.setCreatedAt(new Date());
			course.setUserId(user.getId());
			save(course);
			apiResponseDtoBuilder.withMessage(Constants.COURSE_ADD_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(course);
		} else {
			apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.OK);
		}
	}

	@Override
	public void save(Course course) {

		courseRepository.save(course);
	}

	@Override
	public ApiResponseDtoBuilder getCourseById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Course> course = courseRepository.findById(id);
		if (course.isPresent()) {
			apiResponseDtoBuilder.withMessage(Constants.SUCCESS).withStatus(HttpStatus.OK).withData(course.get());
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}
		return apiResponseDtoBuilder;
	}

	@Override
	public void changeCourseStatusByCourseId(Long courseId, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Course> course = courseRepository.findById(courseId);
		if (course.isPresent()) {
			course.get().setStatus(1);
			apiResponseDtoBuilder.withMessage(Constants.COURSE_STATUS_CHANGE_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(course.get());
		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public ApiResponseDtoBuilder searchFilter(String keyword, Integer limit, Integer page,
			ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			courseRepository.searchCourse(keyword, limit, page, apiResponseDtoBuilder);
			return apiResponseDtoBuilder;
		} catch (Exception e) {
			return apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	public void deleteCourseById(long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		Optional<Course> course = courseRepository.findById(id);
		if (course.isPresent()) {
			courseRepository.deleteById(id);
			apiResponseDtoBuilder.withMessage(Constants.COURSE_DELETED_SUCCESSFULLY).withStatus(HttpStatus.OK)
					.withData(course);

		} else {
			apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
		}

	}

	@Override
	public void updateCourse(@Valid CourseDto courseDto, long id, ApiResponseDtoBuilder apiResponseDtoBuilder) {
		User user = Utility.getSessionUser(userRepository);
		if (user.getRole() == 1 || user.getRole() == 0) {
			Optional<Course> course = courseRepository.findById(id);
			if (course.isPresent()) {
				course.get().setName(courseDto.getName());
				course.get().setStatus(Integer.valueOf(courseDto.getStatus()));
				course.get().setDuration(courseDto.getDuration());
				course.get().setCode(courseDto.getCode());
				course.get().setUpdatedAt(new Date());
				save(course.get());
				apiResponseDtoBuilder.withMessage(Constants.COURSE_UPDATED_SUCCESSFULLY).withStatus(HttpStatus.OK)
						.withData(course.get());
			} else {
				apiResponseDtoBuilder.withMessage(Constants.FAIL).withStatus(HttpStatus.NOT_FOUND);
			}

		} else {
			apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
		}

	}

	@Override
	public long count() {
		return courseRepository.count();
	}

	@Override
	public void getCourses(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			List<Course> courses = courseRepository.findAll();
			apiResponseDtoBuilder.withData(courses).withMessage("Course List").withStatus(HttpStatus.OK);
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG)
					.withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	public void getAssignedCourses(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 1) {
				List<Section> sections = sectionService.getSectionByLecturerId(authUser.getId());
				List<AssignedCourseListResponseDto> responseDtos = new ArrayList<>();
				for (Section section : sections) {
					AssignedCourseListResponseDto assignedCourseDto = new AssignedCourseListResponseDto();
					Optional<Course> course = courseRepository.findById(section.getCourseId());
					if (course.isPresent()) {	
						assignedCourseDto.setCode(course.get().getCode());
						assignedCourseDto.setDuration(course.get().getDuration());
						assignedCourseDto.setId(course.get().getId());
						assignedCourseDto.setName(course.get().getName());
						assignedCourseDto.setSectionId(section.getId());
						assignedCourseDto.setSectionName(section.getName());
						responseDtos.add(assignedCourseDto);
					}
				}
				apiResponseDtoBuilder.withData(responseDtos).withMessage(Constants.COURSE_INFO).withStatus(HttpStatus.OK);
			}else {
				apiResponseDtoBuilder.withMessage(Constants.UNAUTHORIZED).withStatus(HttpStatus.UNAUTHORIZED);
			}
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	public Course findById(Long courseId) {
		Optional<Course> course = courseRepository.findById(courseId);
		return course.isPresent() ? course.get() : null;
	}

}
