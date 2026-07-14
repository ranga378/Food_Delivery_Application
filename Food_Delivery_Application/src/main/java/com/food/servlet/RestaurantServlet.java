package com.food.servlet;

import java.io.IOException;
import java.util.List;

import com.food.DAOImplementation.RestaurantDAOImpl;
import com.food.Model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callingRestaurantServe")
public class RestaurantServlet extends HttpServlet{
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantDAOImpl rdaoi = new RestaurantDAOImpl();
		List<Restaurant> allRestaurants = rdaoi.getAllRestaurants();
		
		req.setAttribute("restaurants", allRestaurants);
		
		RequestDispatcher rd = req.getRequestDispatcher("Restaurant.jsp");
		
		rd.forward(req, resp);
		
		
		
		
		
		
	}

}
