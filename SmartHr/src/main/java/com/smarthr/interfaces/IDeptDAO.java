package com.smarthr.interfaces;

import java.util.List;

import com.smarthr.model.DepartmentDTO;

public interface IDeptDAO {

	public List<DepartmentDTO> listAllDepts();
	
	public int addDept(String Dname,String DStatus);
	
	public void updateDept(int id, String name, int noOfEmp, String status);

	void deleteDept(int id);
}
