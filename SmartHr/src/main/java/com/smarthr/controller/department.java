package com.smarthr.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.smarthr.service.DeptService;


@WebServlet("/department")
public class department extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	DeptService deptService = new DeptService();
       
    public department() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String action = request.getParameter("action");
		
		if ("deleteDept".equals(action)) {

			int id = Integer.parseInt(request.getParameter("id"));

			deptService.deleteDepartment(id);

			response.sendRedirect(request.getContextPath() + "/department");

		}
		else {
		
		request.setAttribute("departments", deptService.listAllDepartment());
		request.getRequestDispatcher("/WEB-INF/jsp/employee/departments.jsp").forward(request, response);
		}
	}

	
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String action = req.getParameter("action");

		if ("addDept".equals(action)) {

			String dname = req.getParameter("dname");
			String dstatus = req.getParameter("dstatus");

			deptService.addDept(dname, dstatus);

			resp.sendRedirect(req.getContextPath() + "/department");

		} else if ("editDept".equals(action)) {

			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			int noOfEmp = Integer.parseInt(req.getParameter("noOfEmp"));
			String status = req.getParameter("status");

			deptService.updateDept(id, name, noOfEmp, status);

			resp.sendRedirect(req.getContextPath() + "/department");

		}
	}

}
