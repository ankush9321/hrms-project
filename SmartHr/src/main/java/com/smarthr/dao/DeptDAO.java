package com.smarthr.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smarthr.interfaces.IDeptDAO;
import com.smarthr.model.DepartmentDTO;
import com.smarthr.util.DBConnection;

public class DeptDAO implements IDeptDAO {

	@Override
	public List<DepartmentDTO> listAllDepts() {
		List<DepartmentDTO> departments = new ArrayList<>();

		String sql = "{call deptlist()}";

		try (Connection connection = DBConnection.getConnection();
				CallableStatement statement = connection.prepareCall(sql);
				ResultSet rs = statement.executeQuery()) {

			while (rs.next()) {

				DepartmentDTO dept = new DepartmentDTO();

				dept.setId(rs.getInt("DepartmentId"));
				dept.setName(rs.getString("Name"));
				dept.setNoOfEmp(rs.getInt("NoOfEmployee"));
				dept.setStatus(rs.getString("Status"));
				dept.setCreatedBy(rs.getString("CreatedBy"));
				dept.setModifiedBy(rs.getString("ModifiedBy"));

				departments.add(dept);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return departments;
	}

	@Override
	public int addDept(String Dname, String DStatus) {

		int result = 0;

		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call addDept(?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setString(1, Dname);
			statement.setString(2, DStatus);
			result = statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}

	@Override
	public void updateDept(int id, String name, int noOfEmp, String status) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call updateDept(?,?,?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.setString(2, name);
			statement.setInt(3, noOfEmp);
			statement.setString(4, status);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteDept(int id) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call deleteDept(?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
