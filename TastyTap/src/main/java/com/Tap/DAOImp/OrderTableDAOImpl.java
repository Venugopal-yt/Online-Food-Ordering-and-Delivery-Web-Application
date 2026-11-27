package com.Tap.DAOImp;

import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.Tap.Model.OrderTable;
import com.Tap.Utility.DBConnection;

public class OrderTableDAOImpl {
	
	private static final String INSERT_QUERY = "insert into 'orderTable`(UserID,RestaurantID,OrderDate,TotalAmount,status,paymentMethod)(?,?,?,?,?,?)";

	public int  addOrder(OrderTable order){
		int orderId=0;
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement st =con.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS);
			st.setInt(1,order.getUserId());
			st.setInt(2,order.getRestaurantId());
			st.setTimestamp(3,order.getOrderDate());
			st.setDouble(4, order.getToatalAmount());
			st.setString(5, order.getStatus());
			st.setString(6,order.getPaymentMethod());
			
			st.executeUpdate();
			
			ResultSet res = st.getGeneratedKeys();
			if(res.next()) {
			 orderId =res.getInt(1);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderId;
		
	}

}
