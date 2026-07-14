package com.food.DAOImplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.UserDAO;
import com.food.Model.User;
import com.food.utility.DBConnection;

public class UserDAOImpl implements UserDAO {

	private static final String INSERT_QUERY="INSERT INTO `food_delivery_application`.`user`"
			+ " (`username`,`password`,`email`,`address`,`role`,`createdDate`,`lastLogindate`) VALUES(?,?,?,?,?,?,?)";


	private static final String SELECT_QUERY="SELECT * FROM `food_delivery_application`.`user`"
			+ " WHERE `userId`= ?";

	private static final String UPDATE_QUERY="UPDATE `food_delivery_application`.`user`"
			+" SET `username`=?, `password`= ?,`email`=?, `address`=?,`role`=? "
			+ " WHERE `userId`= ?";
	private static final String DELETE_QUERY="DELETE FROM `food_delivery_application`.`user`"
			+ " WHERE `userId`= ?";

	private static final String SELECT_ALL_QUERY="SELECT * FROM user";


	private static final String SELECT_GET_QUERY="SELECT * FROM `food_delivery_application`.`user`"
			+ " WHERE `email`= ? and `password`=?";





	@Override
	public void addUser(User user) {

		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);

			stmt.setString(1,user.getUsername());
			stmt.setString(2,user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());
			stmt.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
			stmt.setTimestamp(7,new Timestamp(System.currentTimeMillis()));


			stmt.executeUpdate();




		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

	@Override
	public User getUser(int userId) {
		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);


			stmt.setInt(1, userId);

			ResultSet result = stmt.executeQuery();

			while(result.next()) {

				User user = new User();


				int Id = result.getInt("userId"); 
				String userName = result.getString("username"); ;
				String password = result.getString("password");
				String email = result.getString("email");
				String address = result.getString("address"); 
				String role = result.getString("role") ;
				Timestamp createdDate = result.getTimestamp("createdDate");
				Timestamp lastLoginDate = result.getTimestamp("lastLoginDate");

				User u = new User(Id,userName, password, email, address, role, createdDate, lastLoginDate);


				return u;

			}


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;


	}


	@Override
	public void updateUser(User user) {
		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);


			stmt.setString(1,user.getUsername());
			stmt.setString(2,user.getPassword());
			stmt.setString(3, user.getEmail());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());
			stmt.setInt(6,user.getUserId());


			stmt.executeUpdate();















		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}











	}

	@Override
	public void deleteUser(int userId) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);


			stmt.setInt(1,userId);



			stmt.executeUpdate();








		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}




	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub

		List<User> list = new ArrayList<User>();

		Connection con = DBConnection.getConnection();

		try {
			Statement stmt = con.createStatement();

			ResultSet result = stmt.executeQuery(SELECT_ALL_QUERY);


			while(result.next()) {

				User user = new User();


				int Id = result.getInt("userId"); 
				String userName = result.getString("username"); ;
				String password = result.getString("password");
				String email = result.getString("email");
				String address = result.getString("address"); 
				String role = result.getString("role") ;
				Timestamp createdDate = result.getTimestamp("createdDate");
				Timestamp lastLoginDate = result.getTimestamp("lastLoginDate");

				User u = new User(Id,userName, password, email, address, role, createdDate, lastLoginDate);
				
				list.add(u);


			}









		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	public User getUser(String name, String pswd) {
		
		Connection con = DBConnection.getConnection();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_GET_QUERY);
			
			pstmt.setString(1, name);
			pstmt.setString(2, pswd);
			
			ResultSet result = pstmt.executeQuery();
			while(result.next()) {



				int Id = result.getInt("userId"); 
				String userName = result.getString("username"); ;
				String password = result.getString("password");
				String email = result.getString("email");
				String address = result.getString("address"); 
				String role = result.getString("role") ;
				Timestamp createdDate = result.getTimestamp("createdDate");
				Timestamp lastLoginDate = result.getTimestamp("lastLoginDate");

				User u = new User(Id,userName, password, email, address, role, createdDate, lastLoginDate);


				return u;

			}

			
			
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}


}
