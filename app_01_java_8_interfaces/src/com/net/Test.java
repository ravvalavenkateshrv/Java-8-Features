package com.net;

public class Test {
	
	public static void main(String[]args)
	{
		SBIApplication sbi=new SBIApplication();
		sbi.printBankName();
		sbi.loanType("carloan");
		
		HDFCApplication hdfc=new HDFCApplication();
		hdfc.aboutBank();
		sbi.aboutBank();
		
		BankApplication bank=new HDFCApplication();
		
	}

}
