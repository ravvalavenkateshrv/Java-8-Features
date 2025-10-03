package com.net.prepredicate;

import java.util.function.Predicate;

import com.net.prefunctionalinterface.Employee;

public class PredicateDemo {

	public static void main(String[] args) {
		
		
		//PREDICATE : BOOLEAN test(T t)
		

		
		
		// CHECK THE EMPLOYEE GENDER MALE OR NOT
		
		Predicate<Employee> isMale=(emp)->{
			
			return emp.getGender()=="male";
		};
		
		
		Predicate<Employee> checkSalary=(emp2)-> emp2.getSalary()>=25000;
		
		
		
		Employee employee=new Employee(3,"venkat","male",260000);
		
		System.out.println(checkSalary.test(employee));

	}

}
