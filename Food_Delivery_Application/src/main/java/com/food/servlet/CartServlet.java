package com.food.servlet;

import java.io.IOException;

import com.food.DAOImplementation.MenuDAOImpl;
import com.food.Model.Cart;
import com.food.Model.CartItems;
//import com.food.Model.Menu;
import com.food.Model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CartServlet")
public class CartServlet  extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		int newRestaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		session.setAttribute("quantity", Integer.parseInt(req.getParameter("quantity")));
		
		Integer restaurantId = (Integer)session.getAttribute("restaurantId");

		
		if(cart==null || newRestaurantId!=restaurantId) {
			 cart = new Cart();
			
			session.setAttribute("cart", cart);
			
			session.setAttribute("restaurantId", newRestaurantId);
		}
		
		
		
		
		
		
		
		
		
		
		String action = req.getParameter("action");

		if(action.equals("add")) {
			addItemToCart(req,cart);
		}else if(action.equals("update")) {
			updateItemToCart(req,cart);
		} else if(action.equals("delete")) {
			deleteItemFromCart(req,cart);
		}
		
		
		session.setAttribute("cart",cart);
		
//		RequestDispatcher rd = req.getRequestDispatcher("Cart.jsp");
//		
//		rd.forward(req, resp);
		resp.sendRedirect("Cart.jsp");
		
	}
	
	
	
	

	
	

	private void deleteItemFromCart(ServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		cart.removeItem(menuId);
		
	}

	private void updateItemToCart(ServletRequest req, Cart cart) {

		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		cart.updateItem(menuId,quantity);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	private void addItemToCart(ServletRequest req, Cart cart) {
		
		
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		
		MenuDAOImpl menuDAO = new MenuDAOImpl();
		Menu menu = menuDAO.getMenu(menuId);
		
		if(menu!=null) {
	
		CartItems cartItems = new CartItems(menuId, menu.getRestaurantId(),menu.getItemName() , menu.getPrice(), quantity);
		
		
		cart.addItem(cartItems);
		}
		
		
		
		
	}
	
		
	

}
