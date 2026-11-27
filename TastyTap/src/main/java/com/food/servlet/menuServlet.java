package com.food.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.Tap.DAOImp.MenuDAOImpl;
import com.Tap.DAOImp.RestaurantDAOImpl;
import com.Tap.Model.Menu;
import com.Tap.Model.Restaurant;


@WebServlet("/menu")
public class menuServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		RestaurantDAOImpl restaurantDAO = new RestaurantDAOImpl();
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		List<Menu> fullMenu = menuDAOImpl.getFullMenu(restaurantId);
		
		for(Menu menu : fullMenu) {
//			System.out.println(menu);
		}
		
		req.setAttribute("fullMenu", fullMenu);
		Restaurant restaurant = restaurantDAO.getRestaurant(restaurantId);

		req.setAttribute("restaurant", restaurant);
		
		RequestDispatcher rqsd = req.getRequestDispatcher("menu.jsp");
		rqsd.forward(req, resp);
		
		
	}
	
}
