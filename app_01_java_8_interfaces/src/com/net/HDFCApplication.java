package com.net;

public class HDFCApplication implements BankApplication {

	
	@Override
	public void printBankName() {
	
		System.out.println("The Bank Name is HDFC");
		
	}

	@Override
	public void loanType(String loanType) {
		
		if(loanType=="homeloan")
		{
			System.out.println("Interest rate is 8%");
		}else if(loanType=="carloan")
		{
			System.out.println("Car Interest rate is 10%");
		}else if(loanType=="personalloan")
		{
			System.out.println("Personal Loan Interest rate is 15%");
		}
		
		
	}

}
