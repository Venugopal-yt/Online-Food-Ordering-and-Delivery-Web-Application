package com.Tap.Model;

import java.sql.Timestamp;
import java.util.Date;

public class OrderTable {
	private int orderId;
	private int userId;
	private int restaurantId;
	private Timestamp orderDate;
	private double toatalAmount;
	private String status;
	private String paymentMethod;

	public OrderTable() {
	}

	public OrderTable(int orderId, int userId, int restaurantId, Timestamp orderDate, double toatalAmount, String status,
			String paymentMethod) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.toatalAmount = toatalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
	}

	

	public OrderTable( int userId, int restaurantId, Timestamp orderDate, double toatalAmount, String status,
			String paymentMethod) {
		super();
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.toatalAmount = toatalAmount;
		this.status = status;
		this.paymentMethod = paymentMethod;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public double getToatalAmount() {
		return toatalAmount;
	}

	public void setToatalAmount(double toatalAmount) {
		this.toatalAmount = toatalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	@Override
	public String toString() {
		return "orderTable [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId
				+ ", orderDate=" + orderDate + ", toatalAmount=" + toatalAmount + ", status=" + status
				+ ", paymentMethod=" + paymentMethod + "]";
	}

	
	




}
