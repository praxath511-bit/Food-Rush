package com.tapModel;

import java.sql.Timestamp;

public class User {
	private int userId;
	private String Name;
	private String email;
	private String address;
	private String password;
	private String phone;
	private Timestamp createdDate;
	private Timestamp lastLoginDate;
	public User() {
		super();
	}
	public User(int userId, String name, String email, String address, String password, String phone,
			Timestamp createdDate, Timestamp lastLoginDate) {
		super();
		this.userId = userId;
		this.Name = name;
		this.email = email;
		this.address = address;
		this.password = password;
		this.phone = phone;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}
	public User(int userId, String name, String email, String address, String password, String phone) {
		this.userId = userId;
		this.Name = name;
		this.email = email;
		this.address = address;
		this.password = password;
		this.phone = phone;
		
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhoneNo(String phone) {
		this.phone = phone;
	}
	public Timestamp getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}
	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", Name=" + Name + ", email=" + email + ", address=" + address + ", password="
				+ password + ", phoneNo=" + phone + ", createdDate=" + createdDate + ", lastLoginDate="
				+ lastLoginDate + "]";
	}
	
	
	
}
