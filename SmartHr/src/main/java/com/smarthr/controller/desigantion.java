package com.smarthr.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.smarthr.service.DeptService;
import com.smarthr.service.DesgService;

@WebServlet("/designation")
public class desigantion extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	DesgService desgService = new DesgService();
	DeptService deptService = new DeptService();
	
    public desigantion() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String action = request.getParameter("action");
		
		if ("deleteDesg".equals(action)) {

			int id = Integer.parseInt(request.getParameter("id"));
			desgService.deleteDesignation(id);

			response.sendRedirect(request.getContextPath() + "/designation");

		} else {
		
		request.setAttribute("designations", desgService.listDesignations());
		request.setAttribute("departments", deptService.listAllDepartment());
		request.getRequestDispatcher("/WEB-INF/jsp/employee/designations.jsp").forward(request, response);
		}
	}


	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		String action = req.getParameter("action");
		
		if ("addDesg".equals(action)) {

			String name = req.getParameter("name");
			int deptId = Integer.parseInt(req.getParameter("deptId"));
			String status = req.getParameter("status");

			desgService.addDesignation(name, deptId, status);

			resp.sendRedirect(req.getContextPath() + "/designation");

		} else if ("editDesg".equals(action)) {

			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			int deptId = Integer.parseInt(req.getParameter("deptId"));
			String status = req.getParameter("status");

			desgService.updateDesignation(id, name, deptId, status);

			resp.sendRedirect(req.getContextPath() + "/designation");

		}
	}

}
