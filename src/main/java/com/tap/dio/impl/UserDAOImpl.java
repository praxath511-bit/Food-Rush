package com.tap.dio.impl;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAO.User_DAO;
import com.tap.util.DOA_connection;
import com.tapModel.Restaurant;
import com.tapModel.User;

public class UserDAOImpl implements User_DAO {

	private static final String Insert_user =
			"INSERT INTO users (name,email,password,address,phone,createDate,lastLoginDate) VALUES (?,?,?,?,?,?,?)";



	@Override
	public boolean addUser(User user) {
	
try(Connection	con=DOA_connection.getConnection();
		PreparedStatement prap=con.prepareStatement(Insert_user);) {
	
	prap.setString(1, user.getName());
	prap.setString(2, user.getEmail());
	prap.setString(3, user.getPassword());
	prap.setString(4, user.getAddress());
	prap.setString(5, user.getPhone());
	prap.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
	prap.setTimestamp(7, new Timestamp(System.currentTimeMillis()));

	
	int res=prap.executeUpdate();
	if(res==1) {
		return true;
	}
	
	
} catch (SQLException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
return false;
	
	}

	@Override
	public User getUser(int id) {
		User user=null;
		String GetUser ="Select * form userData Where id=?";
		try (	Connection con=DOA_connection.getConnection();
				PreparedStatement	prep=con.prepareStatement(GetUser);) {
			
			prep.setInt(1, id);
			ResultSet	res=prep.executeQuery();
			
			 while(res.next()) {
			int Id =res.getInt("id");
			String name=res.getString("name");
			String email=res.getString("email");
			String password=res.getString("password");
			String address=res.getString("address");
			String phone=res.getString("phone");
			
			user =new User(Id, name, email, address, password, phone);
			 }
			
		} catch (Exception e) {
			// TODO: handle exception
		}

	
		return user;
		
	}

	@Override
	public void updateUser(User user) {
		
		
	}

	@Override
	public void deletUser(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

	public User login(String email, String password) {
		User user=null;
		String inset="Select * from userData where email=? and password=?";
		
		
		try (Connection con=DOA_connection.getConnection();
			PreparedStatement statement = con.prepareStatement(inset);) {
			
			statement .setString(1, email);
			statement.setString(2, password);
			
           ResultSet	res=statement.executeQuery();
          while(res.next()) {
			int Id =res.getInt("userId");
			String name=res.getString("name");
			String address=res.getString("address");
			String phone=res.getString("phone");
			user =new User(Id, name, email, address, password, phone);
          }
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return user;
		
	}

}
