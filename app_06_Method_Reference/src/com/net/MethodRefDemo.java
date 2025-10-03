package com.net;

import java.util.function.Function;

public class MethodRefDemo {
	
	
	public static void main(String[] args) {
	
		
		Function<String,Integer> lengths=String::length;
		
		//System.out.println(lengths.toString());
		
		Function<String,String> toCast=String::toLowerCase;
		
		System.out.println(toCast.apply("venkat"));
	}

}
