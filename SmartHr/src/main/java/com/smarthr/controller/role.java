package com.smarthr.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.smarthr.service.RoleService;

/**
 * Servlet implementation class department
 */
@WebServlet("/role")
public class role extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    RoleService roleService = new RoleService(); 
    public role() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setAttribute("roles", roleService.listRoles());
		request.getRequestDispatcher("/WEB-INF/jsp/employee/roles.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String action = req.getParameter("action");
		
		if ("addRole".equals(action)) {

			String name = req.getParameter("name");
			String status = req.getParameter("status");

			roleService.addRole(name, status);

			resp.sendRedirect(req.getContextPath() + "/employees?action=listRole");

		} else if ("editRole".equals(action)) {

			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			String status = req.getParameter("status");

			roleService.updateRole(id, name, status);

			resp.sendRedirect(req.getContextPath() + "/employees?action=listRole");

		} else if ("deleteRole".equals(action)) {

			int id = Integer.parseInt(req.getParameter("id"));

			roleService.deleteRole(id);

			resp.sendRedirect(req.getContextPath() + "/employees?action=listRole");

		}
	}

}
