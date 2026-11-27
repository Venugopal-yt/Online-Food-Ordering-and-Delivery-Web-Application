package com.Tap.DAO;

import java.util.List;

import com.Tap.Model.Menu;



public interface MenuDAO {
	
	void  addMenu(Menu menu );
	Menu getMenu(int MenuID);
	void updateMenu(Menu menu );
	void deleteMenu(int MenuID );
	List<Menu> getFullMenu(int restaurantId);

}
