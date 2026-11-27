package com.Tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.Tap.DAO.MenuDAO;
import com.Tap.Model.Menu;
import com.Tap.Utility.DBConnection;

public class MenuDAOImpl implements MenuDAO{

	private static final String INSERT_QUERY = "insert into `Menu`(RestaurantID,ItemName,Description,Price,IsAvailable,Category,CreatedAt,UpdatedAt,DeletedAt)"
			+ " values(?,?,?,?,?,?,?,?,?) ";
	private static final String SELECT1MENU_QUERY = "select * from Menu where MenuID=?";
	private static final String UPDATE_QUERY = "update `Menu` set restaurantID=?,ItemName=?,Description=?,Price=?,IsAvailable=?,Category=?"
			+ " where MenuID=?";
	private static final String SELECT_QUERY = "select * from menu where restaurantId=?";

	@Override
	public void addMenu(Menu menu) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
			pstmt.setInt(1,menu.getRestaurantID());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setDouble(4, menu.getPrice());
			pstmt.setInt(5, menu.getIsAvailable());
			pstmt.setString(6, menu.getCategory());
			pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, null);
			
			
			int res=pstmt.executeUpdate();
			System.out.println(res+" row affected");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public Menu getMenu(int menuID) {
		Connection con=DBConnection.getConnection();	
		Menu menu=null;
		try {
			PreparedStatement stmt=con.prepareStatement(SELECT1MENU_QUERY);
			stmt.setInt(1, menuID);
			ResultSet res=stmt.executeQuery();
			
			while(res.next()) {
				
				int menuId=res.getInt("MenuID");
				int retID=res.getInt("restaurantID");
				String itemName=res.getString("ItemName");
				String des=res.getString("Description");
				double price=res.getDouble("Price");
				int isAvailabale=res.getInt("IsAvailable");
				String category=res.getString("Category");
			   Timestamp createdAt =res.getTimestamp("CreatedAt");
			   Timestamp updatedAt=res.getTimestamp("updatedAt");
			   Timestamp deletedAt=res.getTimestamp("deletedAt");
			   double rating = res.getInt("rating");
			   
			    menu=new Menu(menuId,retID,itemName,des,price,isAvailabale,category,createdAt,updatedAt,deletedAt,rating);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return menu;
		
	}

	@Override
	public void updateMenu(Menu menu) {
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement ps=con.prepareStatement(UPDATE_QUERY);
			ps.setInt(1,menu.getRestaurantID());
			ps.setString(2,menu.getItemName());
			ps.setString(3, menu.getDescription());
			ps.setDouble(4,menu.getPrice());
			ps.setInt(5,menu.getIsAvailable());
			ps.setString(6, menu.getCategory());
			ps.setInt(7, menu.getMenuID());
			
			int i=ps.executeUpdate();
			System.out.println(i+" row affected");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int MenuID) {
		
		String DELETE_QUERY="delete from `menu` where menuID=?";
		Connection con=DBConnection.getConnection();
		try {
			PreparedStatement stmt=con.prepareStatement(DELETE_QUERY);
			stmt.setInt(1, MenuID);
			int i=stmt.executeUpdate();
			System.out.println(i+" Row affected");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	
	

	@Override
	public List<Menu> getFullMenu(int restaurantId) {
		
		Connection  con=DBConnection.getConnection();
		ArrayList<Menu> list = new ArrayList<Menu>();
		
		try {
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
			stmt.setInt(1,restaurantId);
			  ResultSet res1 = stmt.executeQuery();
			
			while(res1.next()) {
				Menu tpam=ToPrintAllMenuDetails(res1);
				list.add(tpam);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return list;
	}
 
	
	public static Menu ToPrintAllMenuDetails(ResultSet res)throws SQLException {
			int menuId=res.getInt("MenuID");
			int retID=res.getInt("restaurantID");
			String itemName=res.getString("ItemName");
			String des=res.getString("Description");
			double price=res.getDouble("Price");
			int isAvailabale=res.getInt("IsAvailable");
			String category=res.getString("Category");
			String image = res.getString("Imagepath");
		   Timestamp createdAt =res.getTimestamp("CreatedAt");
		   Timestamp updatedAt=res.getTimestamp("updatedAt");
		   Timestamp deletedAt=res.getTimestamp("deletedAt");
		   double rating = res.getDouble("rating");
		   
		   Menu menu=new Menu(menuId,retID,itemName,des,price,isAvailabale,category,image,createdAt,updatedAt,deletedAt,rating);
		
		return menu;
		
	}
	

}
