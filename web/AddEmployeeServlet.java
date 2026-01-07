package com.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.model.Employee;
import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;


@WebServlet("/add-employee")
public class AddEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EmployeeService service=new EmployeeServiceImpl();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("add-employee.jsp").forward(request,response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Employee emp=new Employee();
		emp.setEname(request.getParameter("ename"));
		emp.setEsal(Float.parseFloat(request.getParameter("esal")));
		emp.setEaddr(request.getParameter("eaddr"));
		service.addEmployee(emp);
        response.sendRedirect("employees");

	}

}
