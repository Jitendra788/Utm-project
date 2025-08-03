package com.utm.app.moga;

import java.util.List;

public class ClassSchedule {

	private MogaLecturer lecturer;
	private MogaCourse course;
	private MogaClassroom classroom;
	private List<MogaStudent> students;
	private String timeSlot;

	public ClassSchedule(MogaLecturer lecturer, MogaCourse course, MogaClassroom classroom, List<MogaStudent> students,
			String timeSlot) {
		super();
		this.lecturer = lecturer;
		this.course = course;
		this.classroom = classroom;
		this.students = students;
		this.timeSlot = timeSlot;
	}

	public MogaLecturer getLecturer() {
		return lecturer;
	}

	public void setLecturer(MogaLecturer lecturer) {
		this.lecturer = lecturer;
	}

	public MogaCourse getCourse() {
		return course;
	}

	public void setCourse(MogaCourse course) {
		this.course = course;
	}

	public MogaClassroom getClassroom() {
		return classroom;
	}

	public void setClassroom(MogaClassroom classroom) {
		this.classroom = classroom;
	}

	public List<MogaStudent> getStudents() {
		return students;
	}

	public void setStudents(List<MogaStudent> students) {
		this.students = students;
	}

	public String getTimeSlot() {
		return timeSlot;
	}

	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

}
