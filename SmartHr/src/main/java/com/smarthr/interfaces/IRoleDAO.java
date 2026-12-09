package com.smarthr.interfaces;

import java.util.List;

import com.smarthr.model.DepartmentDTO;
import com.smarthr.model.RoleDTO;

public interface IRoleDAO {

	public List<RoleDTO> listAllRole();
	
	public void addRole(String Dname,String DStatus);
	
	public void updateRole(int id, String name, String status);

	void deleteRole(int id);
}
