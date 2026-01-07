package com.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

/**
 * Servlet implementation class ViewEmployeeServlet
 */
@WebServlet("/employees")
public class ViewEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeService service=new EmployeeServiceImpl();
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 request.setAttribute("employees", service.getAllEmployees());
	        request.getRequestDispatcher("employees.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
		response.sendRedirect("employees");
		
	}
}
