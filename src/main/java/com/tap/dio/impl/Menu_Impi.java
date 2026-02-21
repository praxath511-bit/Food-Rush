package com.tap.dio.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.Menu_DAO;
import com.tap.util.DOA_connection;
import com.tapModel.Menu;


public class Menu_Impi implements Menu_DAO{

	@Override
	public Menu getMenu(int menuId) {
		String GetMenu="Select * from menu where menuId=?";
		Menu menu=null;
		try (Connection connection = DOA_connection.getConnection();
				PreparedStatement statement = connection.prepareStatement(GetMenu);){
			
			statement.setInt(1, menuId);
			
			
			ResultSet rs = statement.executeQuery();
			
			while(rs.next()) {
				int id= rs.getInt("menuId");
				int restaurantId=rs.getInt("restaurantId");
				String itemName=rs.getString("itemName");
				int price=rs.getInt("price");
				String category=rs.getString("category");
				String img =rs.getString("img");
				
			    menu = new Menu(id, restaurantId, itemName, price, category,img);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return menu;
	}

	@Override
	public void addMenu(Menu m) {
	    String insertQuery = "INSERT INTO menu(restaurantId, itemName, price, category) VALUES(?,?,?,?)";
	    
	    try (Connection con = DOA_connection.getConnection();
	         PreparedStatement ps = con.prepareStatement(insertQuery)) {
	        
	        ps.setInt(1, m.getRestaurantId());
	        ps.setString(2, m.getItemName());
	        ps.setInt(3, m.getPrice());
	        ps.setString(4, m.getCategory());
	        
	        int rows = ps.executeUpdate();
	        System.out.println(rows > 0 ? "Menu Inserted Successfully!" : "Menu Insertion Failed!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


	@Override
	public void updateMenu(Menu m) {
	    String updateQuery = "UPDATE menu SET restaurantId=?, itemName=?, price=?, category=? WHERE menuId=?";
	    
	    try (Connection con = DOA_connection.getConnection();
	         PreparedStatement ps = con.prepareStatement(updateQuery)) {
	        
	        ps.setInt(1, m.getRestaurantId());
	        ps.setString(2, m.getItemName());
	        ps.setInt(3, m.getPrice());
	        ps.setString(4, m.getCategory());
	        ps.setInt(5, m.getMenuId());
	        
	        int rows = ps.executeUpdate();
	        System.out.println(rows > 0 ? "Menu Updated Successfully!" : "Menu Update Failed!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


	@Override
	public void deletMenu(int menuId) {
	    String deleteQuery = "DELETE FROM menu WHERE menuId=?";
	    
	    try (Connection con = DOA_connection.getConnection();
	         PreparedStatement ps = con.prepareStatement(deleteQuery)) {
	        
	        ps.setInt(1, menuId);
	        
	        int rows = ps.executeUpdate();
	        System.out.println(rows > 0 ? "Menu Deleted Successfully!" : "Menu Delete Failed!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public List<Menu> getMenuByRestaurnt(int restaurantId) {
		String getAllByRestaurnt="Select * from Menu where RestaurantId=?";
		ArrayList<Menu> menuList = new ArrayList<Menu>();
		
		
		try (Connection con=DOA_connection.getConnection();
				PreparedStatement statement = con.prepareStatement(getAllByRestaurnt);
				){
			
			statement.setInt(1, restaurantId);
			ResultSet res = statement.executeQuery();
			
			while(res.next()) {
				int menuId = res.getInt("menuId");
				int restaurantId1 = res.getInt("restaurantId");
				String iteamName = res.getString("itemName");
				int price = res.getInt("price");
				String category = res.getString("category");
				String img=res.getString("img");
				
				Menu menu = new Menu(menuId,restaurantId1,iteamName,price,category,img);
				menuList.add(menu);	
			}
				
				
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return menuList;
	}
	
	
}


