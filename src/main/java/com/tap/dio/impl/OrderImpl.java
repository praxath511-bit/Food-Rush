package com.tap.dio.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.util.DOA_connection;
import com.tapModel.Order;

public class OrderImpl implements OrderDAO {

	@Override
	public List<Order> getAllOrders() {
		
		return null;
	}

	@Override
	public Order getOrder(int orderId) {
		
		return null;
	}
	
	private static final String InsertOrder = "insert into orders (userId,restaurantId,orderDate,totalAmount,status,paymentMethed,address)"
			+ "values(?,?,?,?,?,?,?)";
	@Override
	public int  addOrder(Order order) {
		
		int orderId=0;
		try (Connection connection = DOA_connection.getConnection();
			PreparedStatement statement = connection.prepareStatement(InsertOrder , Statement.RETURN_GENERATED_KEYS);) {
		
			statement.setInt(1, order.getUserId());
			statement.setInt(2, order.getRestaurantId());
			statement.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			statement.setInt(4, order.getTotalAmount());
			statement.setString(5, order.getStatus());
			statement.setString(6, order.getPaymentMethed());
			statement.setString(7, order.getAddress());
			
	
		int exq = statement.executeUpdate();	
		
		
		ResultSet generatedKeys = statement.getGeneratedKeys();
		if(generatedKeys.next()) {
			orderId =generatedKeys.getInt(1);
		}
		
		else {
			throw new SQLException("cerating order failed , on ID obtained");
		}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return orderId;
		
	}

	@Override
	public void updateOrder(Order order) {
		
		
	}

	@Override
	public void deleteOrder(int orderId) {
		
		
	}

	
	
	
	
}
