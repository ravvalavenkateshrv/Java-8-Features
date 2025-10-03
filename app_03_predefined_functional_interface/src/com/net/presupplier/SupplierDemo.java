package com.net.presupplier;

import java.util.function.Supplier;

public class SupplierDemo {

	public static void main(String[] args) {
		
		Supplier<String> getDetails=()->{
			
			
			return "i love you";
		};
		
	  System.out.println(getDetails.get());

	}

}
