package com.net;

import java.util.function.Supplier;

public class ConstructorRef {

	public static void main(String[] args) {
	
		
		Supplier<Employee> supEmployee=()->new Employee();
		
		Employee e1=supEmployee.get();
		Employee e2=supEmployee.get();
		
	//	System.out.println(e1+" :"+e2);
		
		
		Supplier<Employee> supEmp=Employee::new;
		
		
		Employee e3=supEmp.get();
		Employee e4=supEmp.get();
		
		System.out.println(e3+"  :"+e4);
		
	

	}

}
