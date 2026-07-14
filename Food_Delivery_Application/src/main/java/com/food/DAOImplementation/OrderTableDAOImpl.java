package com.food.DAOImplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.OrderTableDAO;
import com.food.Model.OrderTable;
import com.food.utility.DBConnection;

public class OrderTableDAOImpl implements OrderTableDAO {


	private static final String INSERT_QUERY="INSERT INTO `orderTable`(`orderDate`, `totalAmount`, `status`, `paymentMethod`,`userId`,`restaurantId`) "
			+" VALUES(?,?,?,?,?,?)";

	private static final String SELECT_QUERY="SELECT * FROM `food_delivery_application`.`orderTable`"
			+ " WHERE `orderId`= ?";

	private static final String UPDATE_QUERY="UPDATE `food_delivery_application`.`orderTable`"
			+" SET `totalAmount`= ? , `status`=? `paymentMethod`=? `userId`=? `restaurantId`=? "
			+ " WHERE `orderId`= ?";
	private static final String DELETE_QUERY="DELETE FROM `food_delivery_application`.`orderTable`"
			+ " WHERE `orderId`= ?";

	private static final String SELECT_ALL_QUERY="SELECT * FROM `orderTable`";









	@Override
	public int addOrderItem(OrderTable orderTable) {

		Connection con = DBConnection.getConnection();
		int orderId=0;


		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS);

			pstmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
			pstmt.setFloat(2, orderTable.getTotalAmount());
			pstmt.setString(3, orderTable.getStatus());
			pstmt.setString(4, orderTable.getPaymentMethod());
			pstmt.setInt(5, orderTable.getUserId());
			pstmt.setInt(6, orderTable.getRestaurantId());
			
			pstmt.executeUpdate();
			
			ResultSet res = pstmt.getGeneratedKeys();
			
			if(res.next()) {
				orderId=res.getInt(1);
			}



		
			
			


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return orderId;
















	}

	@Override
	public OrderTable getOrderItem(int orderId) {

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1, orderId);

			ResultSet result = pstmt.executeQuery();

			while(result.next()) {

				int id=result.getInt("orderId");

				Timestamp orderDate=result.getTimestamp("orderDate");

				float totalAmount = result.getFloat("totalAmount");
				String status = result.getString("status");

				String paymentMethod = result.getString("paymentMethod");
				int userId =result.getInt("userId");
				int restaurantId=result.getInt("restaurantId");


				OrderTable ot = new OrderTable(id, orderDate, totalAmount, status, paymentMethod,userId,restaurantId);



				return ot;




			}












		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}




		return null;
	}

	@Override
	public void updateOrderItem(OrderTable orderTable) {


		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);


			pstmt.setFloat(1, orderTable.getTotalAmount());

			pstmt.setString(2,orderTable.getStatus());

			pstmt.setString(3, orderTable.getPaymentMethod());
			pstmt.setInt(4, orderTable.getUserId());
			pstmt.setInt(5, orderTable.getRestaurantId());

			pstmt.setInt(6,orderTable.getOrderId());


			pstmt.executeUpdate();








		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrderItem(int orderId) {


		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);



			pstmt.setInt(1, orderId);

			pstmt.executeUpdate();














		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}













	}

	@Override
	public List<OrderTable> getAllOrderItems() {
		
		List<OrderTable> allOrderTable = new ArrayList<OrderTable>();
		Connection con = DBConnection.getConnection();

		try {
			Statement stmt = con.createStatement();

			ResultSet result = stmt.executeQuery(SELECT_ALL_QUERY);


			while(result.next()) {
				int id=result.getInt("orderId");

				Timestamp orderDate=result.getTimestamp("orderDate");

				float totalAmount = result.getFloat("totalAmount");
				String status = result.getString("status");

				String paymentMethod = result.getString("paymentMethod");
				int userId=result.getInt("userId");
				int restaurantId=result.getInt("restaurantId");
				
				OrderTable ot = new OrderTable(id, orderDate, totalAmount, status, paymentMethod,userId,restaurantId);
				
				allOrderTable.add(ot);
				
				
			}
			return allOrderTable;






		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



		return null;
	}

}
