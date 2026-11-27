package com.Tap.Model;

import java.sql.Timestamp;

//pojo class


public class User {

	private int userID;
	private String userName;
	private String email;
	private String password; 
	private String address;
	private String role;
	private Timestamp createdDate;
	private Timestamp lastLoginDate;


	public User() {

	}

	public User( String userName, String email, String password) {
		super();

		this.userName = userName;
		this.email = email;
		this.password = password;
	}



	public User(String userName, String email, String password, String address, String role) {
		super();
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.role = role;
	}

	public User(String userName, String email, String address, String password,String role, Timestamp createdDate,
			Timestamp lastLoginDate) {
		super();
		this.userName = userName;
		this.email = email;
		this.password=password;
		this.address = address;
		this.role = role;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}

	public User(int userID,String userName,String email,String password,String address, String role, Timestamp createdDate,Timestamp lastLoginDate) {
		super();
		this.userID = userID;
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.address = address;
		this.role = role;
		this.createdDate = createdDate;
		this.lastLoginDate = lastLoginDate;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}


	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Timestamp getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}


	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}


	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}




	public void setPassword(String password) {
		this.password = password;
	}


	public String getPassword() {
		// TODO Auto-generated method stub
		return password;
	}

	@Override
	public String toString() {
		return "User [userID=" + userID + ", userName=" + userName + ", email=" + email + ", address=" + address
				+ ", role=" + role + ", createdDate=" + createdDate + ", lastLoginDate=" + lastLoginDate + "]";
	}
	public static void main(String[] args) {



	}


}
