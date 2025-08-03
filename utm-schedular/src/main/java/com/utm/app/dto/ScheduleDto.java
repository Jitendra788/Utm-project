package com.utm.app.dto;

import java.util.List;

public class ScheduleDto {
	private Long id;
	private List<CourseDto> courses;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public List<CourseDto> getCourses() {
		return courses;
	}
	public void setCourses(List<CourseDto> courses) {
		this.courses = courses;
	}

}
