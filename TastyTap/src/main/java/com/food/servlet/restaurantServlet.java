package com.food.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.Tap.DAOImp.RestaurantDAOImpl;
import com.Tap.Model.Restaurant;


public class restaurantServlet extends HttpServlet {
	

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		RestaurantDAOImpl rs = new RestaurantDAOImpl();
		List<Restaurant> ar = rs.getAllRestaurant();
		
		for (Restaurant restaurant : ar) {
		}
		
		req.setAttribute("ar", ar);
		
		RequestDispatcher reqs = req.getRequestDispatcher("restaurant.jsp");
		reqs.forward(req, resp);
	}
	
}
