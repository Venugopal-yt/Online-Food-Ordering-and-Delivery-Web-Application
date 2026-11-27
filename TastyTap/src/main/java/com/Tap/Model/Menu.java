package com.Tap.Model;

import java.sql.Timestamp;

public class Menu {
	
	
	private int MenuID;
	private int RestaurantID;
	private String ItemName;
	private String Description;
	private double Price;
	private int IsAvailable;
	private String Category;
	private String ImagePath;
	private Timestamp CreatedAt;
	private Timestamp UpdatedAt;
	private Timestamp DeletedAt;
	private double Rating;
	
	
	
	
	
	
	public Menu( int restaurantID, String itemName, String description, double price, int isAvailable,
			String category) {
		super();
		
		RestaurantID = restaurantID;
		ItemName = itemName;
		Description = description;
		Price = price;
		IsAvailable = isAvailable;
		Category = category;
	}
	
	



	public Menu(int menuID, int restaurantID, String itemName, String description, double price, int isAvailable,
			String category, String image, Timestamp createdAt, Timestamp updatedAt, Timestamp deletedAt2,
			double rating2) {
		super();
		MenuID = menuID;
		RestaurantID = restaurantID;
		ItemName = itemName;
		Description = description;
		Price = price;
		IsAvailable = isAvailable;
		Category = category;
		ImagePath = image;
		CreatedAt = createdAt;
		UpdatedAt = updatedAt;
		DeletedAt = deletedAt2;
		Rating = rating2;
	}
	
	
	public Menu(int menuID, int restaurantID, String itemName, String description, double price, int isAvailable,
			String category, Timestamp createdAt, Timestamp updatedAt, Timestamp deletedAt,double rating) {
		super();
		MenuID = menuID;
		RestaurantID = restaurantID;
		ItemName = itemName;
		Description = description;
		Price = price;
		IsAvailable = isAvailable;
		Category = category;
		CreatedAt = createdAt;
		UpdatedAt = updatedAt;
		DeletedAt = deletedAt;
		Rating = rating;
	}



	public int getMenuID() {
		return MenuID;
	}



	public void setMenuID(int menuID) {
		MenuID = menuID;
	}



	public int getRestaurantID() {
		return RestaurantID;
	}



	public void setRestaurantID(int restaurantID) {
		RestaurantID = restaurantID;
	}



	public String getItemName() {
		return ItemName;
	}



	public void setItemName(String itemName) {
		ItemName = itemName;
	}



	public String getDescription() {
		return Description;
	}



	public void setDescription(String description) {
		Description = description;
	}



	public double getPrice() {
		return Price;
	}



	public void setPrice(double price) {
		Price = price;
	}



	public int getIsAvailable() {
		return IsAvailable;
	}



	public void setIsAvailable(int isAvailable) {
		IsAvailable = isAvailable;
	}



	public String getCategory() {
		return Category;
	}



	public void setCategory(String category) {
		Category = category;
	}



	public Timestamp getCreatedAt() {
		return CreatedAt;
	}



	public void setCreatedAt(Timestamp createdAt) {
		CreatedAt = createdAt;
	}



	public Timestamp getUpdatedAt() {
		return UpdatedAt;
	}



	public void setUpdatedAt(Timestamp updatedAt) {
		UpdatedAt = updatedAt;
	}



	public Timestamp getDeletedAt() {
		return DeletedAt;
	}



	public void setDeletedAt(Timestamp deletedAt) {
		DeletedAt = deletedAt;
	}
	
	


	public double getRating() {
		return Rating;
	}



	public void setRating(double rating) {
		Rating = rating;
	}
	
	

	public String getImagePath() {
		return ImagePath;
	}





	public void setImagePath(String imagePath) {
		ImagePath = imagePath;
	}





	@Override
	public String toString() {
		return "Menu [MenuID=" + MenuID + ", RestaurantID=" + RestaurantID + ", ItemName=" + ItemName + ", Description="
				+ Description + ", Price=" + Price + ", IsAvailable=" + IsAvailable + ", Category=" + Category
				+ ", ImagePath=" + ImagePath + ", CreatedAt=" + CreatedAt + ", UpdatedAt=" + UpdatedAt + ", DeletedAt="
				+ DeletedAt + ", Rating=" + Rating + "]";
	}




	
	
	
	
	
	

}
