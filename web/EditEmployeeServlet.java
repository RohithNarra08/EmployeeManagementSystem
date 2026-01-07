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


@WebServlet("/edit-employee")
public class EditEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     private EmployeeService service=new EmployeeServiceImpl();
     
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 int eno = Integer.parseInt(request.getParameter("eno"));
	        request.setAttribute("employee", service.getEmployee(eno));
	        request.getRequestDispatcher("edit-employee.jsp").forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Employee emp=new Employee(	
                Integer.parseInt(request.getParameter("eno")),
                request.getParameter("ename"),
                Float.parseFloat(request.getParameter("esal")),
                request.getParameter("eaddr"));

        service.updateEmployee(emp);
        response.sendRedirect("employees");

	
	}

}
