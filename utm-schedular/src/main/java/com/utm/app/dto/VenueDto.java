package com.utm.app.dto;

public class VenueDto {
	private String venueCode;
	private String name;
	private Long time;
	private long sectionId;

	public String getVenueCode() {
		return venueCode;
	}

	public void setVenueCode(String venusCode) {
		this.venueCode = venusCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getTime() {
		return time;
	}

	public void setTime(Long time) {
		this.time = time;
	}

	public long getSectionId() {
		return sectionId;
	}

	public void setSectionId(long sectionId) {
		this.sectionId = sectionId;
	}

}
