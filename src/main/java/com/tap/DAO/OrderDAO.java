package com.tap.DAO;


import java.util.List;

import com.tapModel.Order;

public interface OrderDAO {

	 List<Order> getAllOrders();

	    Order getOrder(int orderId);

	    int addOrder(Order order);

	    void updateOrder(Order order);

	    void deleteOrder(int orderId);
	
	
}
