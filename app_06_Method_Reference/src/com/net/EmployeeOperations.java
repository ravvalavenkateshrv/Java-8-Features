package com.net;

public class EmployeeOperations {
	
	public   boolean isMaleEmployee(Employee emp)
	{
		
		
		return emp.getGender().equalsIgnoreCase("male");
	}

	public static void main(String[] args) {
		
		EmployeeOperations empls=new EmployeeOperations();
		
		EmployeeOp checkMales=empls::isMaleEmployee;
		
		System.out.println(checkMales.isMaleEmployee(new Employee(1,"venkate","male",23)));
		
		
		

	}

}
