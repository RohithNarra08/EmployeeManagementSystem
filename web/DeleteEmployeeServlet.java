package com.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

@WebServlet("/delete-employee")
public class DeleteEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeService service=new EmployeeServiceImpl();
	
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 service.deleteEmployee(
	                Integer.parseInt(request.getParameter("eno")));
	        response.sendRedirect("employees");
	
	}
	

}
