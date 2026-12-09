package com.smarthr.service;

import java.util.List;

import com.smarthr.dao.DesgDAO;
import com.smarthr.model.DesignationDTO;

public class DesgService {

	DesgDAO desgDao = new DesgDAO();

    public List<DesignationDTO> listDesignations() {
        return desgDao.listDesignations();
    }

    public void addDesignation(String name,int deptId, String status) {
        desgDao.addDesignation(name, deptId, status);
    }

    public void updateDesignation(int id, String name,int deptId, String status) {
        desgDao.updateDesignation(id, name,deptId, status);
    }

    public void deleteDesignation(int id) {
        desgDao.deleteDesignation(id);
    }

}
