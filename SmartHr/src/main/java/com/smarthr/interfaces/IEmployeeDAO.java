package com.smarthr.interfaces;

import java.util.List;

import com.smarthr.model.EmployeeDTO;

public interface IEmployeeDAO {

	public List<EmployeeDTO> listEmployees();
	
	public void deleteEmployee(int id);
}
