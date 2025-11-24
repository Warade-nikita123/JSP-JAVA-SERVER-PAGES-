package com.dao;

import java.util.List;

import com.model.Order;

public interface OrderDAO {

	int insertOrder(Order order);
	List<Order> getAllOrders();
	int deleteOrder(int oid);
	int updateOrder(Order order);
	Order findOrderById(int id);

}
