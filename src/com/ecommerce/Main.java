package com.ecommerce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);
	static Cart cart = new Cart();
	public static void main(String[] args) {
		List<Product> products = new ArrayList<>();
		products.add(new Product(1, "laptop", 55000));
		products.add(new Product(2, "mobile", 18000));
		products.add(new Product(3, "headphones", 2000));
		while (true) {
			System.out.println("\n=== E-Commerce System===");
			System.out.println("1. View Products");
			System.out.println("2. Add to Cart");
			System.out.println("3. View Cart");
			System.out.println("4. Checkout");
			System.out.println("5. Exit");
			System.out.println("Choose option: ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				products.forEach(System.out::println);
				break;
			case 2:
				System.out.println("enter product ID: ");
				int id = sc.nextInt();
				products.stream().filter(p -> p.getId() == id)
				.findFirst().ifPresent(p -> cart.addProduct(p));
				break;
			case 3: cart.showCart();
			break;
			case 4:
				cart.checkout();
				FileUtil.saveOrder(cart);
				cart.clear();
				break;
			case 5:
				System.exit(0);
			
			}
		}
	}


	}


