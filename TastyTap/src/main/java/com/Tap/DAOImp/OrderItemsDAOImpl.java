package com.Tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.Tap.Model.OrderItems;
import com.Tap.Utility.DBConnection;

public class OrderItemsDAOImpl {
	
	
	private static final String SQL = "insert into `orderitem`(OrderID,MenuID,Quantity,ItemTotal)(?,?,?,?)";

	public void addOrderItems(OrderItems orderItems) {
		Connection con = DBConnection.getConnection();
		try {
			PreparedStatement pstmt = con.prepareStatement(SQL);
			pstmt.setInt(1,orderItems.getOrderId());
			pstmt.setInt(2,orderItems.getMenuId());
			pstmt.setInt(3,orderItems.getQuantity());
			pstmt.setDouble(4,orderItems.getPrice());
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
