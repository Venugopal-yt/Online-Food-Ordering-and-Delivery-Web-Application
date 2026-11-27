package com.food.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.Tap.DAOImp.UserDAOImpl;
import com.Tap.Model.User;


@WebServlet("/register")
public class registerServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
//		String conformpassword = req.getParameter("conformpassword");
		

		System.out.println("Name: " + name);
		System.out.println("Email: " + email);
		System.out.println("Password received: " + (password != null));
	    if (name == null || email == null || password == null
                || name.isBlank() || email.isBlank() || password.isEmpty()) {
            resp.sendRedirect("register.html");
            return;
        }
		
		String hashpw = BCrypt.hashpw(password, BCrypt.gensalt(12));
	User user1 = new User( name, email, hashpw);
		UserDAOImpl user = new UserDAOImpl();
		int i = user.addUser(user1);
		System.out.println("Database insert result: " + i);
		
		
		if(i==1)
		{
			resp.sendRedirect("login.html");
		}else {
			resp.sendRedirect("register.html");
		}
	}
    
}
