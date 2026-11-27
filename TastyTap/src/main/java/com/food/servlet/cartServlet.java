package com.food.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.text.ParseException;

import com.Tap.DAOImp.MenuDAOImpl;
import com.Tap.Model.Cart;
import com.Tap.Model.CartItem;
import com.Tap.Model.Menu;

@WebServlet("/cartServlet")
public class cartServlet extends HttpServlet {
		
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		int newRestaurantId =Integer.parseInt(req.getParameter("restaurantId")) ;
		Integer restaurantId = (Integer)session.getAttribute("restaurantId");
		if(cart==null || restaurantId != newRestaurantId) {
			 cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", newRestaurantId);
	}

		String action = req.getParameter("action");
		
		if(action.equals("add")) {
			addItemToCart(req,cart);
		}else if(action.equals("update")) {
			updateItemInCart(req, cart );
			
		}else {
			removeItemInCart(req,cart);
		}
		  session.setAttribute("cart", cart);

		    resp.sendRedirect(req.getContextPath() + "/cart.jsp");


	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int qty = Integer.parseInt(req.getParameter("qty"));
		MenuDAOImpl menudaoimpl = new MenuDAOImpl();
		Menu menu = menudaoimpl.getMenu(menuId);
		System.out.println("menu iteams inside the cartservlet"+menu);
		
		if(menu != null) {
			CartItem cartItem = new CartItem(menu.getMenuID(), menu.getRestaurantID(), menu.getItemName(), menu.getPrice(), qty);
			
			cart.addItems(cartItem);
		}
		
	
		
	}

	private void updateItemInCart(HttpServletRequest req, Cart cart) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		int qty = Integer.parseInt(req.getParameter("qty"));
		cart.updateIteam(menuId, qty);
	
		
	}

	private void removeItemInCart(HttpServletRequest req, Cart cart) {
		int menuId = Integer.parseInt(req.getParameter("menuId"));
		cart.removeIteam(menuId);
	}
}