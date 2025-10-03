package com.net;

public interface InterfaceB {
	
	public default void getDetails()
	{
		System.out.println("this is from Interface A");
	}

}
