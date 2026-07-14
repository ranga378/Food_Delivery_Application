package com.food.demo;

import java.util.List;
import java.util.Scanner;

import com.food.DAOImplementation.OrderItemDAOImpl;
import com.food.DAOImplementation.OrderTableDAOImpl;
import com.food.Model.OrderItem;
import com.food.Model.OrderTable;

public class Launch {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter user name");
//		
//		String userName = sc.next();
//		
//		System.out.println("Enter user password");
//		
//		String password = sc.next();
//		System.out.println("Enter user email");
//		
//		String email = sc.next();
//		
//		System.out.println("Enter user address");
//		
//		String address = sc.next();
//		
//		System.out.println("Enter user role");
//		
//		String role = sc.next();
////		
////		
//	   User u = new User(userName,password,email,address,role);
////	   
//	   
//	   UserDAOImpl udao = new UserDAOImpl();
//	   List<User> allUsers = udao.getAllUsers();
//	   System.out.println(allUsers);
//	   udao.addUser(u);
	   
	   
//	   User u= udao.getUser(4);
//	   
//	   u.setAddress("Mico Layout");
//	   
//	   
//	   udao.updateUser(u);
//	   System.out.println(u);
//	   udao.deleteUser(1);
	   
//	   System.out.println(u);
//	   udao.getUser()
		
		
		
		
		
//		System.out.println("Enter Restaurant name");
//		
//		String name = sc.nextLine();
//		
//		System.out.println("Enter Restaurant type");
//		
//		String cusineType = sc.next();
//		
//		
//		System.out.println("Enter Restaurant delivery time");
//		
//		int deliveryTime = sc.nextInt();
//		
//		System.out.println("Enter Restaurant address");
//		
//		String address = sc.next();
//		
//		System.out.println("Enter user rating");
//		
//		float rating = sc.nextFloat();
//		
//		System.out.println("Enter user isActive");
//		
//		int isActive = sc.nextInt();
//		
//		Restaurant r = new Restaurant(name,cusineType, deliveryTime, address, rating,isActive);
//		
//		RestaurantDAOImpl rdaoi = new RestaurantDAOImpl();
//		rdaoi.addRestaurant(r);
//		Restaurant r = rdaoi.getRestaurant(1);
//		r.setAddress("BTM");
//		r.setRating(3.00f);
//		r.setIsActive(1);
//		
//		System.out.println(r);
//		rdaoi.updateRestaurant(r);
//		rdaoi.deleteRestaurant(3);
//		List<Restaurant> allRestaurants = rdaoi.getAllRestaurants();
//		
//		for(Restaurant res:allRestaurants ) {
//			System.out.println(res);
//		}
//		System.out.println(allRestaurants);
		
		
		
		
		
//		
//		System.out.println("Enter item name");
//		
//		String itemName = sc.nextLine();
//		
//		System.out.println("Enter description");
//		
//		String description = sc.nextLine();
//		
//		
//		
//		System.out.println("Enter price");
//		
//		float price = sc.nextFloat();
//		
//		System.out.println("Enter isAvailable");
//		
//		int isAvailable = sc.nextInt();
//		
//		System.out.println("Enter category ");
//		
//		String category = sc.next();
//		
//		;
//		
//		Menu m = new Menu(itemName, description, price, isAvailable,category);
//		
//		
//		
//		MenuDAOImpl mdaoi = new MenuDAOImpl();
//		
//		mdaoi.addMenu(m);
		
//		Menu m = mdaoi.getMenu(1);
		
//		m.setPrice(245.20f);
//		
//		System.out.println(m);
//		mdaoi.updateMenu(m);
		
//		List<Menu> allMenu = mdaoi.getAllMenu();
//		
//		System.out.println(allMenu);
		
		
		
		
//		System.out.println("Enter Amount");
//		
//		float ampunt = sc.nextFloat();
//		
//		sc.nextLine();
//		
//		System.out.println("Enter status");
//		
//		String status = sc.nextLine();
//		
//		System.out.println("Enter paymentMethos");
//		
//		String paymentMethos = sc.next();
		
//		System.out.println("Enter category ");
//		
//		String category = sc.next();
//		
		
//		OrderTable ot = new OrderTable( ampunt, status, paymentMethos);
//		
//		OrderTableDAOImpl otdaoi = new OrderTableDAOImpl();
//		
//		
//		otdaoi.addOrderItem(ot);
//		
//		OrderTable ot = otdaoi.getOrderItem(1);
//		
//		System.out.println(ot);
//		
//		List<OrderTable> allOrderItems = otdaoi.getAllOrderItems();
//		
//		System.out.println(allOrderItems);
		
		
		
		
		

//		System.out.println("Enter quantity");
//		
//		int quantity = sc.nextInt();
//		
//		System.out.println("Enter totalAmt");
//		
//		float totalAmt = sc.nextFloat();
//		
//		
//		
//		OrderItem oi = new OrderItem(quantity, totalAmt);
//		
		OrderItemDAOImpl oidaoi = new OrderItemDAOImpl();
		
		
//		oidaoi.addOrderItem(oi);
		
//		OrderItem oi = oidaoi.getOrderItem(1);
		
		
//		System.out.println(oi);
//		
//		oi.setQuantity(10);
//		
//		oidaoi.updateOrderItem(oi);
		
		
//		oidaoi.deleteOrderItem(3);
		
//		List<OrderItem> allOrderItem = oidaoi.getAllOrderItem();
//		
//		System.out.println(allOrderItem);
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
