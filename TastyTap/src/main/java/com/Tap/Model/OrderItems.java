package com.Tap.Model;

public class OrderItems {
	int orderIteamId;
	int orderId;
	int menuId;
	int quantity;
	double price;
	public OrderItems() {
		super();
	}
	public OrderItems(int orderIteamId, int orderId, int menuId, int quantity, double price) {
		super();
		this.orderIteamId = orderIteamId;
		this.orderId = orderId;
		this.menuId = menuId;
		this.quantity = quantity;
		this.price = price;
	}
	public OrderItems(int orderId, int menuId, int quantity, double price) {
		super();
		this.orderId = orderId;
		this.menuId = menuId;
		this.quantity = quantity;
		this.price = price;
	}
	public int getOrderIteamId() {
		return orderIteamId;
	}
	public void setOrderIteamId(int orderIteamId) {
		this.orderIteamId = orderIteamId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double iteamTotal) {
		this.price = iteamTotal;
	}
	@Override
	public String toString() {
		return "OrderIteam [orderIteamId=" + orderIteamId + ", orderId=" + orderId + ", menuId=" + menuId
				+ ", quantity=" + quantity + ", price=" + price + "]";
	}
	

}
