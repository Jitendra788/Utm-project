package com.utm.app.dto;

public class AdminDashboardResponseDto {

	private long totalCourses;
	private long totalStudents;
	private long totalTeachers;

	public long getTotalCourses() {
		return totalCourses;
	}

	public void setTotalCourses(long totalCourses) {
		this.totalCourses = totalCourses;
	}

	public long getTotalStudents() {
		return totalStudents;
	}

	public void setTotalStudents(long totalStudents) {
		this.totalStudents = totalStudents;
	}

	public long getTotalTeachers() {
		return totalTeachers;
	}

	public void setTotalTeachers(long totalTeachers) {
		this.totalTeachers = totalTeachers;
	}

}
