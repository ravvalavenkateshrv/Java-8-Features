package com.net;

import java.util.Optional;

public class OptionalDemo {
	
	public static Optional<String> getValue()
	{
		return Optional.ofNullable(null);
	}

	
	public void printTheOptionalClassValue()
	{
		
		if(getValue().isPresent())
		{
			System.out.println(getValue().get());
		}else
		{
			System.out.println("NOT PRESENTED");
		}
		
	}
	public static void main(String[] args) {
	
		
		OptionalDemo demo=new OptionalDemo();
		demo.printTheOptionalClassValue();
		

	}

}
