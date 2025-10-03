package com.net;

public class SBIApplication implements BankApplication {

	@Override
	public void printBankName() {
	
		System.out.println("The Bank Name is SBI");
		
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
		
		BankApplication.rbiGuidlince();
		
	}
	
	
	@Override
	public void aboutBank()
	{
		
		System.out.println("We have updated bank details here of SBI");
	}
	
	
	
}
