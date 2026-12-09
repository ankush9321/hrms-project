package com.smarthr.service;

import java.util.List;

import com.smarthr.dao.DeptDAO;
import com.smarthr.dao.RoleDAO;
import com.smarthr.model.DepartmentDTO;
import com.smarthr.model.RoleDTO;

public class RoleService {
	
	RoleDAO dao = new RoleDAO();
	
	public List<RoleDTO> listRoles() {

        return dao.listAllRole();
    }

	public void addRole(String name, String status) {
		dao.addRole(name , status);
	}

	public void updateRole(int id, String name, String status) {
		dao.updateRole(id, name, status);
	}

	public void deleteRole(int id) {
		dao.deleteRole(id);
	}


}
