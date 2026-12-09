
package com.smarthr.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smarthr.interfaces.IEmployeeDAO;
import com.smarthr.model.EmployeeDTO;
import com.smarthr.util.DBConnection;

public class EmployeeDAO implements IEmployeeDAO {

	@Override
	public List<EmployeeDTO> listEmployees() {

		List<EmployeeDTO> employees = new ArrayList<>();

		String procedure = "{CALL employeeList()}";

		try (Connection con = DBConnection.getConnection();
				CallableStatement cs = con.prepareCall(procedure);
				ResultSet rs = cs.executeQuery()) {

			while (rs.next()) {

				EmployeeDTO emp = new EmployeeDTO();

				emp.setId(rs.getInt("id"));
				emp.setEmployeeId(rs.getInt("employeeId"));
				emp.setFirstName(rs.getString("firstName"));
				emp.setLastName(rs.getString("lastName"));
				emp.setEmail(rs.getString("email"));
				emp.setPhone(rs.getString("phone"));
				emp.setDepartmentId(rs.getInt("departmentId"));
				emp.setDepartmentName(rs.getString("departmentName"));
				emp.setDesignationId(rs.getInt("designationId"));
				emp.setDesignationName(rs.getString("designationName"));
				emp.setJoiningDate(rs.getTimestamp("joiningDate"));
				emp.setProfileImage(rs.getString("profileImage"));
				emp.setStatus(rs.getString("status"));
				emp.setGender(rs.getString("gender"));
				emp.setAddress(rs.getString("address"));
				emp.setAbout(rs.getString("about"));
				emp.setReportingManager(rs.getString("reportingManager"));
				emp.setCreatedBy(rs.getString("createdBy"));
				emp.setModifiedBy(rs.getString("modifiedBy"));

				employees.add(emp);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return employees;
	}
	

	@Override
	public void deleteEmployee(int id) {
		try {
			String sql = "{call deleteEmployee(?)}";
			Connection con = DBConnection.getConnection();
			CallableStatement cs = con.prepareCall(sql);
			cs.setInt(1, id);
			cs.executeUpdate();
		} catch (Exception e) {
			System.out.println(e);
		}
	}


	public void addEmployee(EmployeeDTO dto) {
	    String procedure = "{CALL addEmployee(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";

	    try (Connection con = DBConnection.getConnection();
	         CallableStatement cs = con.prepareCall(procedure)) {

	        cs.setString(1, dto.getFirstName());
	        cs.setString(2, dto.getLastName());
	        cs.setString(3, dto.getEmail());
	        cs.setString(4, dto.getPassword());          // Maps to PasswordHash
	        cs.setString(5, dto.getPhone());
	        cs.setInt(6, dto.getRoleId());               // Maps to RoleId (e.g., 2)
	        cs.setInt(7, dto.getDepartmentId());
	        cs.setInt(8, dto.getDesignationId());
	        cs.setTimestamp(9, dto.getJoiningDate());    // Maps to DateOfJoining
	        cs.setTimestamp(10, dto.getDob());           // Maps to DateOfBirth
	        cs.setString(11, dto.getGender());
	        cs.setString(12, dto.getAddress());
	        cs.setString(13, dto.getAbout());
	        cs.setString(14, dto.getProfileImage());
	        cs.setString(15, dto.getReportingManager());
	        cs.setString(16, dto.getStatus());
	        cs.setString(17, dto.getCreatedBy());

	        cs.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


}
