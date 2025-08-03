package com.utm.app.moga;

import java.util.List;

public class MogaStudent {
	private Long id;
	private String name;
	private List<String> availableTimes;

	public MogaStudent(Long id, String name, List<String> availableTimes) {
		super();
		this.id = id;
		this.name = name;
		this.availableTimes = availableTimes;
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

	public List<String> getAvailableTimes() {
		return availableTimes;
	}

	public void setAvailableTimes(List<String> availableTimes) {
		this.availableTimes = availableTimes;
	}

}
