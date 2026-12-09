package com.smarthr.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smarthr.interfaces.IDesgDAO;
import com.smarthr.model.DepartmentDTO;
import com.smarthr.model.DesignationDTO;
import com.smarthr.util.DBConnection;

public class DesgDAO implements IDesgDAO {

	@Override
	public List<DesignationDTO> listDesignations() {
		List<DesignationDTO> designation = new ArrayList<>();

		String sql = "{call desglist()}";

		try (Connection connection = DBConnection.getConnection();
				CallableStatement statement = connection.prepareCall(sql);
				ResultSet rs = statement.executeQuery()) {

			while (rs.next()) {

				DesignationDTO dept = new DesignationDTO();

				dept.setId(rs.getInt("DesignationId"));
				dept.setDesgname(rs.getString("desgName"));
				dept.setDeptname(rs.getString("deptName"));
				dept.setNoOfEmp(rs.getInt("NoOfEmployee"));
				dept.setStatus(rs.getString("Status"));
				dept.setCreatedBy(rs.getString("CreatedBy"));
				dept.setModifiedBy(rs.getString("ModifiedBy"));

				designation.add(dept);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return designation;
	}

	@Override
	public void addDesignation(String DesgName, int deptId, String status) {

		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call addDesg(?,?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setString(1, DesgName);
			statement.setInt(2, deptId);
			statement.setString(3, status);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void updateDesignation(int id, String name,int DeptId, String status) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call updateDesg(?,?,?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.setString(2, name);
			statement.setInt(3, DeptId);
			statement.setString(4, status);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteDesignation(int id) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call deleteDesg(?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
