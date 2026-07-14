package com.food.servlet;

import java.io.IOException;


import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import javax.swing.text.html.HTMLEditorKit.InsertHTMLTextAction;

import com.food.DAOImplementation.UserDAOImpl;
import com.food.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		String name = req.getParameter("email");
		String pswd = req.getParameter("password");
		
//		InsertHTMLTextAction
		
		
		PrintWriter out = resp.getWriter();
		
		
		
		UserDAOImpl udaoi = new UserDAOImpl();
//		User u = new User();
		
		List<User> allUsers = udaoi.getAllUsers();
		boolean check=false;
		
		for(User x:allUsers) {
			
			if(x.getEmail().equals(name) && x.getPassword().equals(pswd)) {
//				out.println("<h1>"+name +" Welcome");
				check=true;
				
			}
			}
		
		if(check) {
			out.println("<h1> Welcome "+name);
		
		
		
		
		
		}else {
			
			out.println("<h1> Please register");
			RequestDispatcher rd = req.getRequestDispatcher("register.html");
			rd.include(req, resp);
			
		}
		
		User user = udaoi.getUser(name,pswd);
		
		
	
		
		if(user!=null){

		    HttpSession session=req.getSession();

		    session.setAttribute("loggedInUser", user);

		    resp.sendRedirect("callingRestaurantServe");
		}
		
		
		HttpSession session = req.getSession();
		
		session.setAttribute("user", session);
		
		
		
		
		
		
	}
	









}
