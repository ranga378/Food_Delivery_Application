package com.food.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.food.DAOImplementation.UserDAOImpl;
import com.food.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CallingRegisterServlet")
public class RegisterServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		String name = req.getParameter("username");
		String pswd = req.getParameter("password");
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		
		User u = new User(name, pswd, email, address, role);
		
		UserDAOImpl udaoi = new UserDAOImpl();
		
		udaoi.addUser(u);

	PrintWriter out = resp.getWriter();
	
	
	
	
	
	RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
	rd.forward(req, resp);
	
	
	}

}
