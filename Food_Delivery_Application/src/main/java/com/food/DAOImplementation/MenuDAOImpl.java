package com.food.DAOImplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.food.DAO.MenuDAO;
import com.food.Model.Menu;
import com.food.Model.Restaurant;
import com.food.Model.User;
import com.food.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String INSERT_QUERY="INSERT INTO `menu`(`itemname`, `description`, `price`, `isAvailable`, `category`,`createdAt`,"
			+ "`updatedAt`,`deletedAt`,`restaurantId`,`imagePath`) "
			+" VALUES(?,?,?,?,?,?,?,?,?,?)";

	private static final String SELECT_QUERY="SELECT * FROM `food_delivery_application`.`menu`"
			+ " WHERE `menuId`= ?";

	private static final String UPDATE_QUERY="UPDATE `food_delivery_application`.`menu`"
			+" SET `itemname`= ? ,`description`=?,`price`=?,`isAvailable`=?, `category`=? , `restaurantId`=?  ,`imagePath`=? "
			+ " WHERE `menuId`= ?";
	private static final String DELETE_QUERY="DELETE FROM `food_delivery_application`.`menu`"
			+ " WHERE `menuId`= ?";

	private static final String SELECT_ALL_QUERY="SELECT * FROM `menu`";
	
	private static final String SELECT_1_QUERY="SELECT * FROM `food_delivery_application`.`menu`"
			+ " WHERE `restaurantId`= ? ";

	
	


	@Override
	public void addMenu(Menu menu) {

		Connection con = DBConnection.getConnection();


		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);

			pstmt.setString(1, menu.getItemName());
			pstmt.setString(2, menu.getDescription());
			pstmt.setFloat(3, menu.getPrice());
			pstmt.setInt(4, menu.getIsAvailable());
			pstmt.setString(5, menu.getCategory());
			pstmt.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(8,new Timestamp(System.currentTimeMillis()));
			pstmt.setInt(9,menu.getRestaurantId());


			pstmt.executeUpdate();


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public Menu getMenu(int menuId) {
		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY);

			pstmt.setInt(1,menuId);


			ResultSet result = pstmt.executeQuery();

			while(result.next()) {
				int Id=result.getInt("menuId");
				String  itemname=result.getString("itemname");
				String  description=result.getString("description");
				float price =result.getFloat("price");
				int isAvailable=result.getInt("isAvailable");
				String  category=result.getString("category");
				Timestamp createdAt=result.getTimestamp("createdAt");
				Timestamp updatedAt=result.getTimestamp("updatedAt");
				Timestamp deletedAt=result.getTimestamp("deletedAt");
				int restaurantId=result.getInt("restaurantId");
				String imagePath=result.getString("imagePath");
				
				
				



				Menu m= new Menu(Id,itemname, description, price, isAvailable, category,createdAt,updatedAt,deletedAt,restaurantId,imagePath);

				return m;


			}












		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public void updateMenu(Menu menu) {
		
		Connection con = DBConnection.getConnection();

		try {
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);


			stmt.setString(1,menu.getItemName());
			stmt.setString(2,menu.getDescription());
			stmt.setFloat(3, menu.getPrice());
			stmt.setInt(4, menu.getIsAvailable());
			stmt.setString(5, menu.getCategory());
			stmt.setInt(6, menu.getRestaurantId());

			stmt.setInt(7, menu.getMenuId());


			stmt.executeUpdate();















		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

	@Override
	public void deleteMenu(int menuId) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);


			stmt.setInt(1,menuId);



			stmt.executeUpdate();















		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



	}

	@Override
	public List<Menu> getAllMenu() {
		// TODO Auto-generated method stub

				List<Menu> list = new ArrayList<Menu>();

				Connection con = DBConnection.getConnection();

				try {
					Statement stmt = con.createStatement();

					ResultSet result = stmt.executeQuery(SELECT_ALL_QUERY);


					while(result.next()) {

						Menu menu = new Menu();


						int Id = result.getInt("menuId"); 
						String itemname = result.getString("itemname"); ;
						String description = result.getString("description");
						float price = result.getFloat("price");
						int isAvailable = result.getInt("isAvailable"); 
						String category = result.getString("category") ;
						Timestamp createdAt = result.getTimestamp("createdAt");
						Timestamp updatedAt = result.getTimestamp("updatedAt");
						Timestamp deletedAt = result.getTimestamp("deletedAt");
						int restaurantId=result.getInt("restaurantId");
						String imagePath=result.getString("imagePath");

						Menu m = new Menu(Id,itemname, description, price, isAvailable, category, createdAt, updatedAt,deletedAt,restaurantId,imagePath);
						
						list.add(m);


					}









				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return list;
	}
	
	public List<Menu> getMenuByRestaurant(int restaurantId) {
		Connection con = DBConnection.getConnection();
		
		ArrayList<Menu> menuRest = new ArrayList<Menu>();

		try {
			PreparedStatement pstmt = con.prepareStatement(SELECT_1_QUERY);

			pstmt.setInt(1,restaurantId);


			ResultSet result = pstmt.executeQuery();

			while(result.next()) {
				int menuId=result.getInt("menuId");
				String  itemname=result.getString("itemname");
				String  description=result.getString("description");
				float price =result.getFloat("price");
				int isAvailable=result.getInt("isAvailable");
				String  category=result.getString("category");
				Timestamp createdAt=result.getTimestamp("createdAt");
				Timestamp updatedAt=result.getTimestamp("updatedAt");
				Timestamp deletedAt=result.getTimestamp("deletedAt");
				String imagePath=result.getString("imagePath");
				int id=result.getInt("restaurantId");
				
				



				Menu m= new Menu(menuId,itemname, description, price, isAvailable, category,createdAt,updatedAt,deletedAt,id,imagePath);

				menuRest.add(m);


			}
			
			












		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return menuRest;
	}


}
