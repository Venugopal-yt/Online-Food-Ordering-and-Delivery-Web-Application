package com.food.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.Tap.DAOImp.UserDAOImpl;
import com.Tap.Model.User;


@WebServlet("/login")
public class loginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		

		
		UserDAOImpl user = new UserDAOImpl();
		User userDAO = user.getUserByName(name);
		

	    if (userDAO == null) {
	        System.out.println("User not found: " + name);
	        resp.sendRedirect("login.html?error=invalid");
	        return;
	    }
		String dbpassword = userDAO.getPassword();
		
		 if (BCrypt.checkpw(password, dbpassword)) {
			 HttpSession session = req.getSession();

			 session.setAttribute("user", userDAO);

			 System.out.println("Login successful");
			 System.out.println("User stored: " + session.getAttribute("user"));
			 System.out.println("Session ID: " + session.getId());

			 String redirectURL = (String) session.getAttribute("redirectAfterLogin");

			    if (redirectURL != null) {
			        session.removeAttribute("redirectAfterLogin");
			        resp.sendRedirect(redirectURL);
			    } else {
			        resp.sendRedirect("rest");
			    }
			
		        
		    } else {
		        System.out.println("Incorrect password");
		        
		        resp.sendRedirect("login.html?error=invalid");
		    }
		
	}
	
	
}
