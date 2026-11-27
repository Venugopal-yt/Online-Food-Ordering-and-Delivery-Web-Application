package com.Tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.Tap.DAO.UserDAO;
import com.Tap.Model.User;
import com.Tap.Utility.DBConnection;

public class UserDAOImpl implements UserDAO{
	private static final String GET_QUERY = "select * from user where userID=?";

	final String INSERT_QUERY ="insert into `user`(userName,email,password,address,role,createdDate,lastLoginDate) "
			+ "values(?,?,?,?,?,?,?)";
	private static final String GET_USER_BY_NAME ="SELECT * FROM `user` WHERE userName = ?";
	@Override
	public int addUser(User user) {
		Connection con =DBConnection.getConnection();
		try {
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getEmail());
			stmt.setString(3, user.getPassword());
			stmt.setString(4, user.getAddress());
			stmt.setString(5, user.getRole());
			stmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			stmt.setTimestamp(7,new Timestamp(System.currentTimeMillis()));


			int i=stmt.executeUpdate();
			System.out.println(i);
			return i;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return 0;
		}
	}



	public User getUserByName(String userName) {

		Connection con = DBConnection.getConnection();
		User user = null;

		try {
			PreparedStatement stmt = con.prepareStatement(GET_USER_BY_NAME);
			stmt.setString(1, userName);

			ResultSet res = stmt.executeQuery();

			if (res.next()) {
				user = extractUserFromResultSet(res);
			}

			return user;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}


	@Override
	public User getUser(int userID) {
		Connection con=DBConnection.getConnection();
		User user=null;
		try {
			PreparedStatement stmt=con.prepareStatement(GET_QUERY);

			stmt.setInt(1, userID);
			ResultSet res=stmt.executeQuery();

			while(res.next()) {
				int id=res.getInt("userID");
				String name=res.getString("userName");
				String email=res.getString("email");
				String password=res.getString("password");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp createdDate =res.getTimestamp("createdDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");

				user = new User(id,name,email,password,address,role,createdDate,lastLoginDate);

			}
			return user;



		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void updateUser(User user) {
		String UPDATE_QUERY="update `user` set userName=?, email=?, password=?, address=?, lastLoginDate=? "
				+ " where userID=? ";
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(UPDATE_QUERY);
			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getEmail());
			stmt.setString(3, user.getPassword());
			stmt.setString(4, user.getAddress());
			stmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			stmt.setInt(6,user.getUserID());

			int i=stmt.executeUpdate();
			System.out.println(i);


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deleteUser(int userID) {
		String DELETE_QUERY="delete from `user` where userID =?";
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(DELETE_QUERY);
			statement.setInt(1,userID);
			int i=statement.executeUpdate();
			System.out.println(i);




		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<User> getAllUser() {
		String   SELECT_QUERY="select * from user";
		Connection con = DBConnection.getConnection();

		ArrayList<User> list = new ArrayList<User>();

		try {
			Statement statement = con.createStatement();
			ResultSet res=statement.executeQuery(SELECT_QUERY);

			while(res.next()) {
				User userFromResultSet = extractUserFromResultSet(res);
				list.add(userFromResultSet);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return list;
	}



	public static User extractUserFromResultSet( ResultSet res) throws SQLException{
		int id=res.getInt("userID");
		String name=res.getString("userName");
		String email=res.getString("email");
		String password=res.getString("password");
		String address=res.getString("address");
		String role=res.getString("role");
		Timestamp createdDate =res.getTimestamp("createdDate");
		Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");

		User user = new User(id,name,email,password,address,role,createdDate,lastLoginDate);
		return user;

	}



		
	}


