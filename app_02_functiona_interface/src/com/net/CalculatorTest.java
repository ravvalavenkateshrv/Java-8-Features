package com.net;

public class CalculatorTest {

	public static void main(String[] args) {
		
		CalOperations addOperation=(int a,int b)->{
			
			System.out.println("Add the values");
			int c=a+b;
			return c;
		};
		
	//	System.out.println(addOperation.add(3, 5));
		
		
		SubOperation sub=(int value1,int value2)->{
			
			System.out.println("Sub operations");
			return value1-value2;
		};
		
		System.out.println(sub.substraction(39,12));
	}

}
