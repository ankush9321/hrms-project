package com.smarthr.service;

import java.util.List;

import com.smarthr.dao.DeptDAO;
import com.smarthr.model.DepartmentDTO;

public class DeptService {
	
	DeptDAO dao = new DeptDAO();
	
	public List<DepartmentDTO> listAllDepartment() {

        return dao.listAllDepts();
    }
	
	public int addDept(String Dname,String DStatus) {
		return dao.addDept(Dname, DStatus);
	}
	
	public void updateDept(int id, String name, int noOfEmp, String status) {
		dao.updateDept(id,name,noOfEmp,status);
	};
	
	public void deleteDepartment(int id) {
		dao.deleteDept(id);
	}

}
