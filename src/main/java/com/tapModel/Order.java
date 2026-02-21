package com.tapModel;

import java.sql.Timestamp;

public class Order {
		
	private int orderId;
	private int userId;
	private int restaurantId;
	private Timestamp orderDate;
	private int totalAmount;
	private String status;
	private String paymentMethed;
	private String address;
	
	
	
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Order(int orderId, int userId, int restaurantId, Timestamp orderDate, int totalAmount, String status,
			String paymentMethed, String address) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMethed = paymentMethed;
		this.address = address;
	}



	public int getOrderId() {
		return orderId;
	}



	public void setOrderId(int orderId) {
		this.orderId = orderId;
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



	public Timestamp getOrderDate() {
		return orderDate;
	}



	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}



	public int getTotalAmount() {
		return totalAmount;
	}



	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public String getPaymentMethed() {
		return paymentMethed;
	}



	public void setPaymentMethed(String paymentMethed) {
		this.paymentMethed = paymentMethed;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", orderDate="
				+ orderDate + ", totalAmount=" + totalAmount + ", status=" + status + ", paymentMethed=" + paymentMethed
				+ ", address=" + address + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
}
