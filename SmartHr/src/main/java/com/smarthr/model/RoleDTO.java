package com.smarthr.model;

public class RoleDTO {

	private int id;
	private String name;
	private String status;
	private String createdBy;
	private String modifiedBy;

	public RoleDTO() {
		super();
	}

	public RoleDTO(int id, String name, int noOfEmp, String status, String createdBy, String modifiedBy) {
		super();
		this.id = id;
		this.name = name;
		this.status = status;
		this.createdBy = createdBy;
		this.modifiedBy = modifiedBy;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

}
