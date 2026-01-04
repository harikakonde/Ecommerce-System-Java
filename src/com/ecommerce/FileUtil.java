package com.ecommerce;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {
	public static void saveOrder(Cart cart) {
		try (FileWriter fw = new FileWriter("data/orders.txt", true)) {
			fw.write("Order placed successfully\n");
			
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}


	}


