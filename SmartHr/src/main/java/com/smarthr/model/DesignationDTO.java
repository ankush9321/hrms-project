package com.smarthr.model;

public class DesignationDTO {
	
	private int id;
	private String Desgname;
	private String Deptname;
	private int noOfEmp;
	private String status;
	private String createdBy;
	private String modifiedBy;
	
	public DesignationDTO() {
		super();
	}

	public DesignationDTO(int id, String desgname, String deptname, int noOfEmp, String status, String createdBy,
			String modifiedBy) {
		super();
		this.id = id;
		Desgname = desgname;
		Deptname = deptname;
		this.noOfEmp = noOfEmp;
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

	public String getDesgname() {
		return Desgname;
	}

	public void setDesgname(String desgname) {
		Desgname = desgname;
	}

	public String getDeptname() {
		return Deptname;
	}

	public void setDeptname(String deptname) {
		Deptname = deptname;
	}

	public int getNoOfEmp() {
		return noOfEmp;
	}

	public void setNoOfEmp(int noOfEmp) {
		this.noOfEmp = noOfEmp;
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

	@Override
	public String toString() {
		return "DesignationDTO [id=" + id + ", Desgname=" + Desgname + ", Deptname=" + Deptname + ", noOfEmp=" + noOfEmp
				+ ", status=" + status + ", createdBy=" + createdBy + ", modifiedBy=" + modifiedBy + "]";
	}
	
	

}
