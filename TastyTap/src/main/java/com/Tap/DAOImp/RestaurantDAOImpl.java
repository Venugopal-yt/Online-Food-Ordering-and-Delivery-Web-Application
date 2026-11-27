package com.Tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.Tap.DAO.RestaurantDAO;
import com.Tap.Model.Restaurant;
import com.Tap.Utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
	
	private static final String INSERT_QUERY = "insert into `restaurant`(name, cuisineType, deliveryTime, address, adminUserId, rating, isActive, imagepath) values(?,?,?,?,?,?,?,?)";
	private static final String GET_QUERY = "select * from `restaurant` where restaurantId=?";
	private static final String UPDATE_QUERY = "update `restaurant` set name=?, cuisineType=?, deliveryTime=?, address=?, adminUserId=?, rating=?, isActive=?, imagepath=? where restaurantId=?";
	private static final String DELETE_QUERY = "delete from `restaurant` where restaurantID=?";
	private static final String SELECT_ALL_QUERY = "select * from `restaurant`";

	@Override
	public void addRestuarant(Restaurant restaurant) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY);
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserID());
			pstmt.setDouble(6, restaurant.getRating());
			pstmt.setInt(7, restaurant.getActive());
			pstmt.setString(8, restaurant.getImagepath());
			
			int res = pstmt.executeUpdate();
			System.out.println(res + " row affected");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		Connection con = DBConnection.getConnection();
		Restaurant r = null;
		try {
			PreparedStatement pstmt = con.prepareStatement(GET_QUERY);
			pstmt.setInt(1, restaurantId);
			ResultSet res = pstmt.executeQuery();

			while (res.next()) {
				r = extractRestaurantFromResultSet(res);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return r;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);
			stmt.setString(1, restaurant.getName());
			stmt.setString(2, restaurant.getCuisineType());
			stmt.setInt(3, restaurant.getDeliveryTime());
			stmt.setString(4, restaurant.getAddress());
			stmt.setInt(5, restaurant.getAdminUserID());
			stmt.setDouble(6, restaurant.getRating());
			stmt.setInt(7, restaurant.getActive());
			stmt.setString(8, restaurant.getImagepath()); // ✅ Correctly mapped to index 8
			stmt.setInt(9, restaurant.getRestaurantID());   // ✅ Correctly mapped to WHERE clause index 9

			int i = stmt.executeUpdate();
			System.out.println(i + " Row affected");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);
			stmt.setInt(1, restaurantId);

			int i = stmt.executeUpdate();
			System.out.println(i + " Row affected");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		Connection con = DBConnection.getConnection();
		ArrayList<Restaurant> list = new ArrayList<>();
		try {
			Statement statement = con.createStatement();
			ResultSet res = statement.executeQuery(SELECT_ALL_QUERY);
			while (res.next()) {
				Restaurant r = extractRestaurantFromResultSet(res);
				list.add(r);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public static Restaurant extractRestaurantFromResultSet(ResultSet res) throws SQLException {
		int restaurantID = res.getInt("restaurantID");
		String name = res.getString("name");
		String cuisineType = res.getString("CuisineType");
		int deliveryTime = res.getInt("deliveryTime");
		String address = res.getString("address");
		int adminUserID = res.getInt("adminUserID");
		double rating = res.getDouble("rating");
		int isActive = res.getInt("isActive");
		String imagepath = res.getString("imagepath");

		Restaurant r = new Restaurant(restaurantID, name, cuisineType, deliveryTime, address, adminUserID, rating, isActive, imagepath);
		return r;
	}
}