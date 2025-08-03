package com.utm.app.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.utm.app.constants.Constants;
import com.utm.app.dto.AdminDashboardResponseDto;
import com.utm.app.dto.ApiResponseDto.ApiResponseDtoBuilder;
import com.utm.app.model.User;
import com.utm.app.service.ICourseService;
import com.utm.app.service.IDashboardService;
import com.utm.app.service.ISectionService;
import com.utm.app.service.IUserService;

@Service
public class DashboardServiceImpl implements IDashboardService{
	
	@Autowired
	private IUserService userService;
	
	@Autowired
	private ISectionService sectionService;
	
	@Autowired
	private ICourseService courseService;

	@Override
	public void getDashboardData(ApiResponseDtoBuilder apiResponseDtoBuilder) {
		try {
			User authUser = userService.getSessionUser();
			if(authUser.getRole() == 0) {
				AdminDashboardResponseDto dashboardResponseDto = new AdminDashboardResponseDto();
				long totalStudents = userService.countByRole(2);
				long totalTeacher = userService.countByRole(1);
				long totalCourse = courseService.count();
				dashboardResponseDto.setTotalCourses(totalCourse);
				dashboardResponseDto.setTotalStudents(totalStudents);
				dashboardResponseDto.setTotalTeachers(totalTeacher);
				apiResponseDtoBuilder.withData(dashboardResponseDto).withMessage("Dashboard info").withStatus(HttpStatus.OK);
			}else if(authUser.getRole() == 1) {
				apiResponseDtoBuilder.withData("").withMessage("Dashboard info").withStatus(HttpStatus.OK);
			}
			else {
				apiResponseDtoBuilder.withData("").withMessage("Dashboard info").withStatus(HttpStatus.OK);
			}
			
		} catch (Exception e) {
			apiResponseDtoBuilder.withMessage(Constants.SOMETHING_WENT_WRONG).withStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
