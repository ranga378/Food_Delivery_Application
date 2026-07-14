package com.food.Model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	@Override
	public String toString() {
		return "Cart [getItems()=" + getItems() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}





	static Map<Integer,CartItems> items;
	
	public Cart() {
		// TODO Auto-generated constructor stub
		
		items=new HashMap<Integer,CartItems>();
	}
	

	
	
	
	public void setItems(Map<Integer, CartItems> items) {
		
		this.items=items;
		 
	}

	public void addItem(CartItems cartItems) {
		
		int menuId = cartItems.getMenuId();
		
		if(items.containsKey(menuId)) {
			
			CartItems existingCartItem = items.get(menuId);
			existingCartItem.setQuantity(existingCartItem.getQuantity()+1);
			
			
		}else {
			
			items.put(menuId, cartItems);
		}
		
		
		
	}
	
	public Map<Integer, CartItems> getItems() {
		return items;
		
	}





	public void updateItem(int itemId, int quantity) {
		
		if(items.containsKey(itemId)) {
			
			if(quantity>0) {
				
				CartItems existingCartItems = items.get(itemId);
				existingCartItems.setQuantity(quantity);
			}else {
				items.remove(itemId);
			}
			
		}
		
		
		
	}





	public void removeItem(int menuId) {
		// TODO Auto-generated method stub
		items.remove(menuId);
	}
	

	

	
	
	

}
