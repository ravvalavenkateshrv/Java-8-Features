package com.net.operation;

public class EmployeeApplication {
	
	public static void main(String[]args)
	{
		EmployeeOperations operation=(Employee emp)->{
			
			emp.setId(3);
			emp.setName("venkat");
			
			
			return emp.toString();
		};
		
		Employee emp=new Employee(3,"venkat");
		
		
		
		
	 FindEmpName findName=(Employee emps)->{
		 
		 String name=emps.getName();
		 
		 return name;
		 
	 };
	 
	 
	 Employee emp2=new Employee(2,"venkat");
	 
	 System.out.println(findName.getEmployeeName(emp2));
	}

}
