package com.utm.app.moga;

public class MogaClassroom {

	private Long id;
	private String name;
	private Week week;
	private Integer capacity;

	public MogaClassroom(Long id, String name, Integer capacity) {
		super();
		this.id = id;
		this.week = new Week();
		this.name = name;
		this.capacity = capacity;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public Week getWeek() {
		return week;
	}

	public void setWeek(Week week) {
		this.week = week;
	}

}
