package com.food.Model;

import java.sql.Timestamp;

public class OrderTable {
	private int orderId;
	private Timestamp orderDate;
	private float totalAmount;
	private String status;
	private String paymentMethod;
	private int userId;
	private int restaurantId;
	
	
	
	public OrderTable() {
		super();
	}



	public OrderTable( float totalAmount, String status, String paymentMethod) {
		super();
//		this.orderDate = orderDate;s
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
	}



	public OrderTable(int orderId, Timestamp orderDate, float totalAmount, String status, String paymentMethod,int userId, int restaurantId) {
		super();
		this.orderId = orderId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
		this.userId=userId;
		this.restaurantId=restaurantId;
	}
	public OrderTable(float totalAmount, String status, String paymentMethod,int userId, int restaurantId) {
		super();
		
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
		this.userId=userId;
		this.restaurantId=restaurantId;
	}



	public int getOrderId() {
		return orderId;
	}



	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}



	public Timestamp getOrderDate() {
		return orderDate;
	}



	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}



	public float getTotalAmount() {
		return totalAmount;
	}



	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public String getPaymentMethod() {
		return paymentMethod;
	}



	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}



	public int getUserId() {
		return userId;
	}



	public void setUserId(int userId) {
		this.userId = userId;
	}



	public int getRestaurantId() {
		return restaurantId;
	}



	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}



	@Override
	public String toString() {
		return "OrderTable [orderId=" + orderId + ", orderDate=" + orderDate + ", totalAmount=" + totalAmount
				+ ", status=" + status + ", paymentMethod=" + paymentMethod + "]";
	}
	
	
	

}
