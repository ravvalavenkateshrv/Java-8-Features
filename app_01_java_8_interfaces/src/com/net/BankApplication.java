package com.net;

public interface BankApplication {
	
	
	public void printBankName();
	
	public void loanType(String loanType);

	
	public static void rbiGuidlince()
	{
		System.out.println("The person Should Be Indian");
		System.out.println("The person Should Be Indian");
	}
	
	default void aboutBank()
	{
		System.out.println("here update about the bank details");
	}
}
