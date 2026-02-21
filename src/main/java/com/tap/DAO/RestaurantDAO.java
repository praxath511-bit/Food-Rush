package com.tap.DAO;

import java.util.List;

import com.tapModel.Restaurant;

public interface RestaurantDAO {
 
	Restaurant getRestaurant(int restaurantId);
	void addRestaurant(Restaurant restaurant);
	void updateRestaurant(Restaurant restaurant);
	void deleteRestaurant(int  restaurantId);
	List<Restaurant> getAllRestaurant();
}
