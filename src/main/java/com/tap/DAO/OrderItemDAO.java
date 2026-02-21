package com.tap.DAO;

import java.util.List;

import com.tapModel.OrderItem;

public interface OrderItemDAO {

	List<OrderItem> getAllOrders();

    OrderItem getOrder(int orderItemId);

    void addOrderItem(OrderItem orderItem);

    void updateOrderItem(OrderItem orderItem);

    void deleteOrderItem(int orderItemIdId);

}
