package com.Tap.Utility;

import java.sql.Timestamp;
import java.util.List;

import com.Tap.DAOImp.MenuDAOImpl;
import com.Tap.DAOImp.RestaurantDAOImpl;
import com.Tap.DAOImp.UserDAOImpl;
import com.Tap.Model.Menu;
import com.Tap.Model.Restaurant;
import com.Tap.Model.User;


public class Test {
	public static void main(String[] args) {
		//		User user=new User("tejas", "tejas@gmail.com", "tejas@129", "BTM", "customer");
		//		UserDAOImpl daoImpl=new UserDAOImpl();
		//		daoImpl.addUser(user);
		//		

		//		User user = daoImpl.getUser(1);

		//		System.out.println(user); 
		//		daoImpl.deleteUser(4);



		//		UserDAOImpl daoImpl = new UserDAOImpl();
		//		
		//		User user = daoImpl.getUser(1);
		//		user.setEmail("praveenprav@gmail.com");
		//		
		//		
		//		daoImpl.updateUser(user);


//				Restaurant rest=new Restaurant("Burger King", "Fast Food", 30, "Koramangala, Bangalore", 2, 4.3, 1);
//		        RestaurantDAOImpl  impl= new RestaurantDAOImpl(); 
//		        impl.addRestuarant(rest);



//		RestaurantDAOImpl impl = new RestaurantDAOImpl();
//		Restaurant res1=impl.getRestaurant("kfc");
//		System.out.println(res1);

		
////				Menu men=new Menu(2,"chicken65", "Spicy, crispy fried chicken seasoned with Indian spices", 180.00, 1,"Starters");
//				MenuDAOImpl impl = new MenuDAOImpl();
//				Menu menu = impl.getMenu(3);
//				System.out.println(menu);
				
//				MenuDAOImpl impl = new MenuDAOImpl();
//				Menu menu=impl.getMenu(1);
//				menu.setPrice(199);
//				impl.updateMenu(menu);
		
		
		
//		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
//		List<Restaurant> allRestaurant = restaurantDAOImpl.getAllRestaurant();
//		for(Restaurant restaurant : allRestaurant) {
//			System.out.println(restaurant);
//		}
//		}
		
		
		
		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		 Restaurant restaurant = restaurantDAOImpl.getRestaurant(1);
		 restaurant.getImagepath();
		 System.out.println(restaurant);
		
	}
}

