
package com.smarthr.model;

import java.sql.Timestamp;

public class DepartmentDTO {

    private int id;
    private String name;
    private int noOfEmp;
    private String status;
    private String createdBy;
    private String modifiedBy;
    private Timestamp createdDate;

    public DepartmentDTO() {
        super();
    }

    public DepartmentDTO(int id, String name, int noOfEmp, String status,
            String createdBy, String modifiedBy, Timestamp createdDate) {
        super();
        this.id = id;
        this.name = name;
        this.noOfEmp = noOfEmp;
        this.status = status;
        this.createdBy = createdBy;
        this.modifiedBy = modifiedBy;
        this.createdDate = createdDate;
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

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }
}
