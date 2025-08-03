package com.utm.app.dto;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class ClassroomRequestDto {

	@NotNull(message = "Class name cannot be null")
	@NotEmpty(message = "Class name cannot be empty")
	private String name;

	@NotNull(message = "Class capacity cannot be null")
	@Positive
	private Integer capacity;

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

}
