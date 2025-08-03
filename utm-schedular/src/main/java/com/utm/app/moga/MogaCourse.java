package com.utm.app.moga;

public class MogaCourse {

	private Long id;
	private String name;
	private Long sectionId;
	private String sectionName;
	private Integer requiredCapacity;

	public MogaCourse(Long id, String name, Long sectionId, String sectionName, Integer requiredCapacity) {
		super();
		this.id = id;
		this.name = name;
		this.sectionId = sectionId;
		this.sectionName = sectionName;
		this.requiredCapacity = requiredCapacity;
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

	public Long getSectionId() {
		return sectionId;
	}

	public void setSectionId(Long sectionId) {
		this.sectionId = sectionId;
	}

	public String getSectionName() {
		return sectionName;
	}

	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}

	public Integer getRequiredCapacity() {
		return requiredCapacity;
	}

	public void setRequiredCapacity(Integer requiredCapacity) {
		this.requiredCapacity = requiredCapacity;
	}

}
