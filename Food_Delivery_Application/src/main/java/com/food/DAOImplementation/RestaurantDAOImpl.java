package com.food.DAOImplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.RestaurantDAO;
import com.food.Model.Restaurant;
import com.food.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
	private static final String INSERT_QUERY="INSERT INTO `restaurant`(`name`, `cusineType`, `deliveryTime`, `address`, `rating`, `isActive`,`imgPath`) "
			+" VALUES(?,?,?,?,?,?,?)";

	private static final String SELECT_QUERY="SELECT * FROM `food_delivery_application`.`restaurant`"
			+ " WHERE `restaurantId`= ?";

	private static final String UPDATE_QUERY="UPDATE `food_delivery_application`.`restaurant`"
			+" SET `name`= ? ,`cusineType`=?,`deliveryTime`=?,`address`=?, `isActive`=?"
			+ " WHERE `restaurantId`= ?";
	private static final String DELETE_QUERY="DELETE FROM `food_delivery_application`.`restaurant`"
			+ " WHERE `restaurantId`= ?";

	private static final String SELECT_ALL_QUERY="SELECT * FROM `restaurant`";

	

	@Override
	public void addRestaurant(Restaurant restaurant) {
		
		Connection con = DBConnection.getConnection();
		
		
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCusineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setFloat(5, restaurant.getRating());
			pstmt.setInt(6, restaurant.getIsActive());
			pstmt.setString(7, restaurant.getImgPath());
			
			
			pstmt.executeUpdate();
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		
		Connection con = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);
			
			pstmt.setInt(1,restaurantId);
			
			
			ResultSet result = pstmt.executeQuery();
			
			while(result.next()) {
				int restauranrId=result.getInt("restaurantId");
				String  name=result.getString("name");
				String  cusineType=result.getString("cusineType");
				int deliveryTime =result.getInt("deliveryTime");
				String  address=result.getString("address");
				
				float rating=result.getFloat("rating");
				int isActive=result.getInt("isActive");
				String imgPath=result.getNString("imgPath");
				
				
				
				Restaurant rest = new Restaurant(restauranrId,name, cusineType, deliveryTime, address, rating,isActive,imgPath);
				
				return rest;
				
				
			}
			
			
			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		
		Connection con = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(UPDATE_QUERY);
			
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCusineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getIsActive());
			
			pstmt.setInt(6, restaurant.getRestaurantId());
			pstmt.setString(7, restaurant.getImgPath());
			
			
			pstmt.executeUpdate();
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		
		Connection con = DBConnection.getConnection();
		
		
		try {
			PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY);
			
			pstmt.setInt(1,restaurantId);
			
			pstmt.executeUpdate();
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		
		Connection con = DBConnection.getConnection();
		
		List<Restaurant> allRest = new ArrayList<Restaurant>();
		
		
		try {
			Statement stmt = con.createStatement();
			
			
			ResultSet result = stmt.executeQuery(SELECT_ALL_QUERY);
			
			
			while(result.next()) {
				int restaurantId=result.getInt("restaurantId");
				String name= result.getString("name");
				String cusineType= result.getString("cusineType");
				int deliveryTime= result.getInt("deliveryTime");
				String address=result.getString("address");
				float rating=result.getFloat("rating");
				int isActive=result.getInt("isActive");
				String imgPath=result.getString("imgPath");
				
				Restaurant r = new Restaurant(restaurantId, name, cusineType, deliveryTime, address, rating, isActive,imgPath);
				
				allRest.add(r);
				
				
			}
			
			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return allRest;
	}

}
