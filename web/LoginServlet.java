package com.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.userService.UserService;
import com.userService.UserServiceImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
      private UserService service=new UserServiceImpl();
      
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String role=service.login(request.getParameter("username"),request.getParameter("password"));
		if(role!=null) {
			HttpSession session=request.getSession();
			session.setAttribute("loggedIn", true);
			session.setAttribute("role", role);
			response.sendRedirect("employees");
		}else {
			response.sendRedirect("login.jsp?error=true");
		}
	}

}
