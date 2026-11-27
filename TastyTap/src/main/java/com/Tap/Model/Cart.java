package com.Tap.Model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	public Map<Integer,CartItem> items;


	public Cart() {
		items = new HashMap<Integer,CartItem>();
	}

	public Map<Integer, CartItem> getItems() {
		return items;
	}
	public  void addItems(CartItem cartItem) {
		
		int menuId = cartItem.getMenuId();
		
		if(items.containsKey(menuId)) {
			CartItem existingCartItem = items.get(menuId);
			existingCartItem.setQty(existingCartItem.getQty()+1);
		}else {
			items.put(menuId,cartItem);
		}
		
	}

	public void updateIteam(int menuId, int qty) {
		if(items.containsKey(menuId)) {
			if(qty<=0) {
				items.remove(menuId);
			}else {
				CartItem existingCartItem = items.get(menuId);
				existingCartItem.setQty(qty);
			}
			
		}
	}

	public void removeIteam(int menuId) {
		items.remove(menuId);
		
	}

}

