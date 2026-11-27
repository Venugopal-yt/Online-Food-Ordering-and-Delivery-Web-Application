package com.Tap.DAO;

import java.util.List;

import com.Tap.Model.Restaurant;
import com.Tap.Model.User;


public interface RestaurantDAO {

	void  addRestuarant(Restaurant restaurant);
	Restaurant getRestaurant(int restaurantId);
	void updateRestaurant(Restaurant restaurant);
	void deleteRestaurant(int RestaurantId);
	List<Restaurant> getAllRestaurant();





}
