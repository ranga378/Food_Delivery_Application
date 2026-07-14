package com.food.Model;

public class OrderItem {
	
	private int orderItemID;
	private int quantity;
	private float itemTotal;
	private int orderId;
	private int menuId;
	
	public OrderItem() {
		super();
	}
	
	
	public OrderItem(int orderItemID, int quantity, float itemTotal, int orderId, int menuId) {
		super();
		this.orderItemID = orderItemID;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
		this.orderId = orderId;
		this.menuId = menuId;
	}


	public OrderItem(int quantity, float itemTotal,int orderId,int menuId) {
		super();
		this.quantity = quantity;
		this.itemTotal = itemTotal;
		this.orderId=orderId;
		this.menuId=menuId;
	}

	public OrderItem(int orderItemID, int quantity, float itemTotal) {
		super();
		this.orderItemID = orderItemID;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
	}

	public int getOrderItemID() {
		return orderItemID;
	}

	public void setOrderItemID(int orderItemID) {
		this.orderItemID = orderItemID;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public float getItemTotal() {
		return itemTotal;
	}

	public void setItemTotal(float itemTotal) {
		this.itemTotal = itemTotal;
	}
	
	

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getMenuId() {
		return menuId;
	}

	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}

	@Override
	public String toString() {
		return "OrderItem [orderItemID=" + orderItemID + ", quantity=" + quantity + ", itemTotal=" + itemTotal + "]";
	}



	
	
	

}
