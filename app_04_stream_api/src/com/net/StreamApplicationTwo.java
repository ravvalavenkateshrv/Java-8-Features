package com.net;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamApplicationTwo {
	
	public void employeeCountBasedOnCity()
	{
		List<Employee> allEmployees=EmployeeApplication.addAllEmployees();
		
	Map<Object,Long> countBasedCity=	allEmployees
		         .stream()
		         .collect(Collectors.groupingBy(e->e.getGender(),Collectors.counting()));
		         
		
	
	System.out.println(countBasedCity);
	}
	
	// GET AVARAGE SALARY OF EMPLOYEES BASED ON GENDER
	
	public void agvSalaryBasedonGender()
	{
		List<Employee> allEmployees=EmployeeApplication.addAllEmployees();
		
	Map<String,Double> avgSalary=	allEmployees
		           .stream()
		           .collect(Collectors.groupingBy(e->e.getGender(),Collectors.averagingDouble(e->e.getSalary())));
		
	
	System.out.println(avgSalary);
	}
	
	// SUM OF ALL EMPLOYEES
	
	public void sumOfAllEmployees()
	{
		
		List<Employee> allEmployees=EmployeeApplication.addAllEmployees();
		
	int  salary=	allEmployees
		         .stream()
		         .filter(e->e.getGender().equalsIgnoreCase("male"))
		         .collect(Collectors.summingInt(e->e.getSalary()));
		
	
	System.out.println(salary);
	}

	public static void main(String[] args) {
	
		
		StreamApplicationTwo application=new StreamApplicationTwo();
		application.sumOfAllEmployees();
		

	}

}
