package com.food.DAO;

import java.util.List;

import com.food.Model.OrderTable;

public interface OrderTableDAO {
	int addOrderItem(OrderTable orderTable);
	OrderTable getOrderItem(int orderId);
	void updateOrderItem(OrderTable orderTable);
	void deleteOrderItem(int orderId);
	List<OrderTable> getAllOrderItems();


}
