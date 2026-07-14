package com.food.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.food.DAOImplementation.MenuDAOImpl;
import com.food.Model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menuServlet")
public class MenuServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		Integer restaurantId =Integer.parseInt(req.getParameter("restaurantId"));
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		
		List<Menu> menuByRestaurant = menuDAOImpl.getMenuByRestaurant(restaurantId);
//		PrintWriter out = resp.getWriter();
		
	
//		out.println(menuByRestaurant);
//		out.println(restaurantId);
//		System.out.println(restaurantId);
//		System.out.println(menuByRestaurant);
		
		req.setAttribute("menuByRestaurant", menuByRestaurant);
		
		RequestDispatcher rd = req.getRequestDispatcher("Menu.jsp");
		
		rd.forward(req, resp);
		
		
		
		
		
		
		
		
		
		
	}

}
