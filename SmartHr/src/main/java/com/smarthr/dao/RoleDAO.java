package com.smarthr.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smarthr.interfaces.IRoleDAO;
import com.smarthr.model.RoleDTO;
import com.smarthr.util.DBConnection;

public class RoleDAO implements IRoleDAO {

	@Override
	public List<RoleDTO> listAllRole() {
		List<RoleDTO> roles = new ArrayList<>();

		String sql = "{call rolelist()}";

		try (Connection connection = DBConnection.getConnection();
				CallableStatement statement = connection.prepareCall(sql);
				ResultSet rs = statement.executeQuery()) {

			while (rs.next()) {

				RoleDTO role = new RoleDTO();

				role.setId(rs.getInt("RoleId"));
				role.setName(rs.getString("RoleName"));
				role.setStatus(rs.getString("Status"));
				role.setCreatedBy(rs.getString("CreatedBy"));
				role.setModifiedBy(rs.getString("ModifiedBy"));

				roles.add(role);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return roles;
	}

	@Override
	public void addRole(String Dname, String DStatus) {

		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call addRole(?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setString(1, Dname);
			statement.setString(2, DStatus);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateRole(int id, String name, String status) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call updateRole(?,?,?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.setString(2, name);
			statement.setString(3, status);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRole(int id) {
		try {
			Connection connection = DBConnection.getConnection();
			String sql = "{call deleteRole(?)}";
			CallableStatement statement = connection.prepareCall(sql);
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

	

}
