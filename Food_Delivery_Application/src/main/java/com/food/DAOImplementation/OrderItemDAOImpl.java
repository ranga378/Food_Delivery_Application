package com.food.DAOImplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.OrderItemDAO;
import com.food.Model.OrderItem;
import com.food.utility.DBConnection;

public class OrderItemDAOImpl implements  OrderItemDAO{


	private static final String INSERT_QUERY="INSERT INTO `orderItem`(`quantity`, `itemTotal`,`orderId`,`menuId`) "
			+" VALUES(?,?,?,?)";

	private static final String SELECT_QUERY="SELECT * FROM `food_delivery_application`.`orderItem`"
			+ " WHERE `orderItemId`= ?";

	private static final String UPDATE_QUERY="UPDATE `food_delivery_application`.`orderItem`"
			+" SET `quantity`= ? ,`itemTotal`=? ,`orderId`= ? ,`menuId`=? "
			+ " WHERE `orderItemId`= ?";
	private static final String DELETE_QUERY="DELETE FROM `food_delivery_application`.`orderItem`"
			+ " WHERE `orderItemId`= ?";

	private static final String SELECT_ALL_QUERY="SELECT * FROM `orderItem`";


	@Override
	public void addOrderItem(OrderItem orderItem) {

		Connection con = DBConnection.getConnection();


		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);

			pstmt.setInt(1, orderItem.getQuantity());
			pstmt.setFloat(2, orderItem.getItemTotal());
			pstmt.setInt(3, orderItem.getOrderId());
			pstmt.setInt(4, orderItem.getMenuId());


			pstmt.executeUpdate();


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

	@Override
	public OrderItem getOrderItem(int orderItemID) {

		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1,orderItemID);


			ResultSet result = pstmt.executeQuery();

			while(result.next()) {
				int id=result.getInt("orderItemID");
				int  quantity=result.getInt("quantity");
				float  itemTotal=result.getFloat("itemTotal");
				int orderId=result.getInt("orderId");
				int menuId=result.getInt("menuId");



				OrderItem oi = new OrderItem(id, quantity, itemTotal, orderId,menuId);
				return oi;


			}


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);

			pstmt.setInt(1, orderItem.getQuantity());
			pstmt.setFloat(2, orderItem.getItemTotal());
			pstmt.setInt(3, orderItem.getOrderId());
			pstmt.setInt(4, orderItem.getMenuId());
			pstmt.setInt(5, orderItem.getOrderItemID());


			pstmt.executeUpdate();









		} catch (SQLException e) {
			e.printStackTrace();
		}


	}

	@Override
	public void deleteOrderItem(int orderItemID) {

		Connection con = DBConnection.getConnection();


		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);

			pstmt.setInt(1,orderItemID);

			pstmt.executeUpdate();




		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<OrderItem> getAllOrderItem() {
		
		
		Connection con = DBConnection.getConnection();
		
		List<OrderItem> allOrder = new ArrayList<OrderItem>();
		
		
		try {
			Statement stmt = con.createStatement();
			
			
			ResultSet result = stmt.executeQuery(SELECT_ALL_QUERY);
			
			
			while(result.next()) {
				int orderItemId=result.getInt("orderItemId");
				int quantity= result.getInt("quantity");
				float itemTotal=result.getFloat("itemTotal");
				int orderId = result.getInt("orderId");
				int menuId = result.getInt("menuId");

				
				
				OrderItem oi= new OrderItem(orderItemId, quantity, itemTotal,orderId,menuId);
				
				allOrder.add(oi);
				
				
			}
			
			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allOrder;
	}
	
	

}
