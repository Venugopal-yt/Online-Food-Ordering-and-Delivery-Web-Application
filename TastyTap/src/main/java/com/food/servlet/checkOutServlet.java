package com.food.servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

import com.Tap.DAOImp.OrderTableDAOImpl;
import com.Tap.Model.Cart;
import com.Tap.Model.CartItem;
import com.Tap.Model.OrderItems;
import com.Tap.Model.OrderTable;
import com.Tap.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkOut")
public class checkOutServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User user = (User)session.getAttribute("user");
		Cart cart = (Cart)session.getAttribute("cart");
		Double toatalAmount = (Double) session.getAttribute("toatalAmount");
		System.out.println("User from session: " + user);

		System.out.println("Session ID: " + session.getId());

		if (toatalAmount == null) {
		    toatalAmount = 0.0;
		}
		int restaurantID = cart.getItems()
				.values()
				.iterator()
				.next()
				.getRestaurantId();
		
		
		if(user != null) {
			
			if(cart != null && !cart.getItems().isEmpty() ) {
				int userID = user.getUserID();
				String paymentMethod = req.getParameter("paymentMethod");
				
				OrderTable order = new OrderTable( userID,restaurantID,  new Timestamp(System.currentTimeMillis()),  toatalAmount,  "pending", paymentMethod);
				OrderTableDAOImpl orderTableDAOImpl = new OrderTableDAOImpl();
				int orderId = orderTableDAOImpl.addOrder(order);
				
				
				for(CartItem cartItem:cart.getItems().values()) {
					int menuId = cartItem.getMenuId();
					int qty = cartItem.getQty();
					double price = cartItem.getPrice();
					
					OrderItems orderItems = new OrderItems(orderId, menuId, qty,price );
				}
				session.removeAttribute("restaurantID");
				session.removeAttribute("cart");
				session.removeAttribute("toatalAmount");
				resp.sendRedirect("confirm.html");
				
			
			}
			
		}else {
			RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
			requestDispatcher.forward(req, resp);
			
		}
		
		
		
		
		
			
	}


}
