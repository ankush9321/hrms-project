
package com.smarthr.service;

import java.util.List;

import com.smarthr.dao.EmployeeDAO;
import com.smarthr.model.EmployeeDTO;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public List<EmployeeDTO> listEmployees() {
        return dao.listEmployees();
    }

	public void deleteEmployee(int id) {
		dao.deleteEmployee(id);
		
	}
	
	public void addEmpList(EmployeeDTO dto) {
		dao.addEmplist(dto);
	}
}
