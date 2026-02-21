package com.tap.dio.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.util.DOA_connection;
import com.tapModel.Restaurant;
import com.tap.DAO.RestaurantDAO;

public class RestaurantImplimation implements RestaurantDAO {
	@Override
	public Restaurant getRestaurant(int restaurantId) {

		String query = "SELECT * FROM restaurant WHERE restaurantId=?";
		Restaurant restaurant = null;

		try (Connection con = DOA_connection.getConnection(); PreparedStatement prep = con.prepareStatement(query)) {

			prep.setInt(1, restaurantId);
			ResultSet res = prep.executeQuery();

			if (res.next()) { // ✅ REQUIRED

				String name = res.getString("restaurantName");
				String discription = res.getString("Discription"); 
				String address = res.getString("address");
				String rating = res.getString("rating");
				String etd = res.getString("ETD");
				String img = res.getString("img");

				restaurant = new Restaurant(restaurantId, name, discription, address, rating, etd, img);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurant;
	}

	@Override
	public void addRestaurant(Restaurant restaurant) {
		String Addrestaurant = "INSERT INTO restaurant (restaurantId,restaurantName,Discrption,address,rating,ETD)value(?,?,?,?,?,?)";

		try (Connection con = DOA_connection.getConnection();
				PreparedStatement prep = con.prepareStatement(Addrestaurant);) {

			prep.setInt(1, restaurant.getRestaurantId());
			prep.setString(2, restaurant.getRestaurantName());
			prep.setString(3, restaurant.getDiscription());
			prep.setString(4, restaurant.getAddress());
			prep.setString(5, restaurant.getRating());
			prep.setString(6, restaurant.getETD());

			int res = prep.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		String Update = "update restaurant set restaurantId=?,restaurantName=?,Discrption=?,address=?,rating=?,ETD=?";

		try (Connection con = DOA_connection.getConnection(); PreparedStatement prep = con.prepareStatement(Update);) {

			prep.setInt(1, restaurant.getRestaurantId());
			prep.setString(2, restaurant.getRestaurantName());
			prep.setString(3, restaurant.getDiscription());
			prep.setString(4, restaurant.getAddress());
			prep.setString(5, restaurant.getRating());
			prep.setString(6, restaurant.getETD());

			int res = prep.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRestaurant(int restaurantId) {

		String delete = "DELETE FROM Restaurant where RestaurantId=?";

		try (Connection con = DOA_connection.getConnection(); PreparedStatement prep = con.prepareStatement(delete);) {

			prep.setInt(1, restaurantId);

			int res = prep.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

	@Override
	public List<Restaurant> getAllRestaurant() {

		String getAll = "SELECT * FROM restaurant";
		ArrayList<Restaurant> restaurantlist = new ArrayList<>();

		try (Connection con = DOA_connection.getConnection(); PreparedStatement prep = con.prepareStatement(getAll)) {

			ResultSet res = prep.executeQuery();

			while (res.next()) {

				int id = res.getInt("restaurantId");
				String name = res.getString("restaurantName");
				String description = res.getString("Discription"); 
				String address = res.getString("address");
				String rating = res.getString("rating");
				String etd = res.getString("ETD");
				String img = res.getString("img");

				Restaurant restaurant = new Restaurant(id, name, description, address, rating, etd, img);

				restaurantlist.add(restaurant);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurantlist;
	}

}
