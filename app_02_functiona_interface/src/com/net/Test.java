package com.net;

public class Test {
	
	public static void main(String[]args)
	{
		BankLoan emiCalculate=(int principle,int nofOfMonths,double interestRate)->{
			
			System.out.println("calculateing EMI values");
			
			double calculate=interestRate/(nofOfMonths* principle);
			
			return calculate;
			};
			
			System.out.println(emiCalculate.getLoanEmiValue(20000,3,3.5));
	}
	

}
