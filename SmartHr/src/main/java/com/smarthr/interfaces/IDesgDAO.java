package com.smarthr.interfaces;

import java.util.List;

import com.smarthr.model.DesignationDTO;

public interface IDesgDAO {

	public List<DesignationDTO> listDesignations();
	
	public void addDesignation(String DesgName, int deptId,String status);
	
	public void updateDesignation(int id, String name,int DeptId, String status);
	
	public void deleteDesignation(int id);

	

}
