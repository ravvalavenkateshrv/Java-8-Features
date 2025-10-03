package com.net;

public class MainApplication {
	
	
	public static void main(String[]args)
	{
		
		//  1 WAY
		BankLoan hdfcLoan=(int principle, int noOfMonths, double roi)->{
			
			System.out.println("principleamount  :"+principle);
			System.out.println("principleamount  :"+noOfMonths);
			System.out.println("principleamount  :"+roi);
			
			double value=44.33;
			return value;
		};
		
	 //  2 WAY
		
   BankLoan axisLoan=(principle,noOfMonths,roi)->{
			
			System.out.println("principleamount  :"+principle);
			System.out.println("principleamount  :"+noOfMonths);
			System.out.println("principleamount  :"+roi);
			
			double value=44.33;
			return value;
		};
		
		
		
		//  3 WAY 
		
		BankLoan sbiLoan=(principle,noOfMonths,roi) -> 3.4;
	
		
		
		// 4 WAY 
		
	//	Age calculateAge= age -> System.out.println("The age is"+age);
		
	     
		
		PrintWord word= () -> System.out.println("hello world");
		
		word.printHelloWorld();
		
	}

}
