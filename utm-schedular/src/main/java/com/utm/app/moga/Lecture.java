package com.utm.app.moga;

public class Lecture {
	private MogaLecturer professor;
	private String subject;
	private StudentGroups studentGroup;
	
	//represents one lecture having professor and subject
	
	Lecture(MogaLecturer prof, String sub){
		this.professor=prof;
		this.subject=sub;
	}

	public MogaLecturer getProfessor() {
		return professor;
	}

	public void setProfessor(MogaLecturer professor) {
		this.professor = professor;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public StudentGroups getStudentGroup() {
		return studentGroup;
	}

	public void setStudentGroup(StudentGroups studentGroup) {
		this.studentGroup = studentGroup;
	}
}
