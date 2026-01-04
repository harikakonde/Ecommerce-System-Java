package com.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Cart {
	List<CartItem> items = new ArrayList<>();
	public void addProduct(Product product) {
		for (CartItem item : items) {
			if (item.product.getId() == product.getId()) {
				item.quantity++;
				return;
				
			}
		}
		items.add(new CartItem(product));
		System.out.println("Added to cart");
	}
	public void showCart() {
		double total = 0;
		for (CartItem item : items) {
			double price = item.quantity * item.product.getPrice();
			total = total + price;
			System.out.println(item.product + "x" + item.quantity);
			System.out.println("Total: ₹" + total); }
		}
		
		
		public void checkout() {
			System.out.println("Order placed successfully!");
		}
		
		public void clear() {
			items.clear();
		}
	}



	


