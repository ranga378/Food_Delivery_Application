package com.food.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import com.food.DAOImplementation.OrderItemDAOImpl;
import com.food.DAOImplementation.OrderTableDAOImpl;
import com.food.Model.Cart;
import com.food.Model.CartItems;
import com.food.Model.OrderItem;
import com.food.Model.OrderTable;
import com.food.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		User user = (User)session.getAttribute("loggedInUser");
//		Integer quantity = (Integer)session.getAttribute("quantity");
		Integer restaurantId = (Integer)session.getAttribute("restaurantId");
		String paymentMode = req.getParameter("paymentMode");
		Float finalAmount = (float) (Double.parseDouble(req.getParameter("finalAmount")));
		int userId = user.getUserId();
//		
		PrintWriter out = resp.getWriter();
//		
		
		OrderTable orderTable = new OrderTable(finalAmount, "delivered", paymentMode, userId, restaurantId);
		
		OrderTableDAOImpl orderImpl = new OrderTableDAOImpl();
		
		int orderId = orderImpl.addOrderItem(orderTable);
		
		
		
		
		Cart cart =(Cart) session.getAttribute("cart");
		
//		String menuId = req.getParameter("menuId");
		
		Map<Integer, CartItems> items = cart.getItems();
		
		OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();
//		orderItemDAOImpl.addOrderItem(orderItem);
		
		
		
		
		for(CartItems item : items.values()) {

		    OrderItem oi =
		        new OrderItem(
		            item.getQuantity(),
		            finalAmount,
		            orderId,
		            item.getMenuId()
		        );

		    orderItemDAOImpl.addOrderItem(oi);
		}
		req.setAttribute("orderId", orderId);
		req.setAttribute("amount", finalAmount);
		req.setAttribute("paymentMode", paymentMode);

		RequestDispatcher rd =
		req.getRequestDispatcher("OrderPlaced.jsp");

		rd.forward(req, resp);
		
		session.removeAttribute("cart");
		session.removeAttribute("restaurantId");
		session.removeAttribute("cart");
	
		
		
		
		
	}

}
