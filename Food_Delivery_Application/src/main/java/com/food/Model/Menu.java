package com.food.Model;

import java.sql.Timestamp;

public class Menu {
	private int menuId;
	private String itemName;
	private String description;
	private float price;
	private int isAvailable;
	private String category;
	private Timestamp createdAt;
	private Timestamp updatedAt;
	private Timestamp deletedAt;
	private int restaurantId;
	private String imagePath;
	
	
	
	public Menu() {
		super();
	}



	public Menu(int menuId, String itemName, String description, float price, int isAvailable,String category, Timestamp createdAt,
			Timestamp updatedAt, Timestamp deletedAt,int restaurantId,String imagePath) {
		super();
		this.menuId = menuId;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.category=category;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.deletedAt = deletedAt;
		this.restaurantId=restaurantId;
		this.imagePath=imagePath;
	}



	public Menu(String itemName, String description, float price, int isAvailable, String category) {
		super();
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.category=category;
		
	}



	public int getMenuId() {
		return menuId;
	}



	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}



	public String getItemName() {
		return itemName;
	}



	public void setItemName(String itemName) {
		this.itemName = itemName;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public float getPrice() {
		return price;
	}



	public void setPrice(float price) {
		this.price = price;
	}



	public int getIsAvailable() {
		return isAvailable;
	}



	public void setIsAvailable(int isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	



	public String getCategory() {
		return category;
	}



	public void setCategory(String category) {
		this.category = category;
	}



	public Timestamp getCreatedAt() {
		return createdAt;
	}



	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}



	public Timestamp getUpdatedAt() {
		return updatedAt;
	}



	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}



	public Timestamp getDeletedAt() {
		return deletedAt;
	}



	public void setDeletedAt(Timestamp deletedAt) {
		this.deletedAt = deletedAt;
	}
	



	public int getRestaurantId() {
		return restaurantId;
	}



	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}



	public String getImagePath() {
		return imagePath;
	}



	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}



	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", itemName=" + itemName + ", description=" + description + ", price=" + price
				+ ", isAvailable=" + isAvailable + ", category=" + category + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + ", deletedAt=" + deletedAt + "]";
	}
	
	
	
	
	
	

}
