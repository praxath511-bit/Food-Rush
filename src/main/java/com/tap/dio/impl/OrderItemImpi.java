package com.tap.dio.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.util.DOA_connection;
import com.tapModel.OrderItem;

public class OrderItemImpi implements OrderItemDAO {
	Connection con = DOA_connection.getConnection();

	@Override
	public List<OrderItem> getAllOrders() {
	    List<OrderItem> list = new ArrayList<>();
	    String query = "SELECT * FROM orderItem";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            OrderItem item = new OrderItem(
	                    rs.getInt("orderItemId"),
	                    rs.getInt("orderId"),
	                    rs.getInt("menuId"),
	                    rs.getInt("quantity"),
	                    rs.getInt("totalPrice")
	            );
	            list.add(item);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public OrderItem getOrder(int orderItemId) {
	    OrderItem item = null;
	    String query = "SELECT * FROM orderItem WHERE orderItemId = ?";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, orderItemId);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            item = new OrderItem(
	                    rs.getInt("orderItemId"),
	                    rs.getInt("orderId"),
	                    rs.getInt("menuId"),
	                    rs.getInt("quantity"),
	                    rs.getInt("totalPrice")
	            );
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return item;
	}

	@Override
	public void addOrderItem(OrderItem orderItem) {
	    String query = "INSERT INTO orderItem(orderId, menuId, quantity, totalPrice) VALUES(?,?,?,?)";

	    try { 
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, orderItem.getOrerId());
	        ps.setInt(2, orderItem.getMenuId());
	        ps.setInt(3, orderItem.getQuantity());
	        ps.setInt(4, orderItem.getTotalPrice());

	        ps.executeUpdate();
	   

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	@Override
	public void updateOrderItem(OrderItem orderItem) {
	    String query = "UPDATE orderItem SET orderId=?, menuId=?, quantity=?, totalPrice=? WHERE orderItemId=?";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, orderItem.getOrerId());
	        ps.setInt(2, orderItem.getMenuId());
	        ps.setInt(3, orderItem.getQuantity());
	        ps.setInt(4, orderItem.getTotalPrice());
	        ps.setInt(5, orderItem.getOderItemId());

	        ps.executeUpdate();
	        

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void deleteOrderItem(int orderItemId) {
	    String query = "DELETE FROM orderItem WHERE orderItemId=?";

	    try {
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, orderItemId);
	        ps.executeUpdate();
	       

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	
	
	
	
	
}
