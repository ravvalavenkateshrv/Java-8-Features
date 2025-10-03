package com.net;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamApplication {

	// GET ALL FEMALE  EMPLOYEE USEING COLLECTOR CLASS
	
	public void getAllFemalEmployees()
	
	{
		List<Employee> allEmployees=EmployeeApplication.addAllEmployees();
		
	List<String> getMapEmployees=allEmployees
		        .stream()
		        .filter(e->e.getGender().equalsIgnoreCase("female"))
		        .map(e->e.getName())
		        .collect(Collectors.toList());
		       
	
	
	System.out.println(getMapEmployees);
	}
	
	// COLLECT ALL EMPLOYEES INFORMATION AS THEIR ID AND NAMES
	
	public void collectIdAndNames()
	{
		List<Employee> allEmployees=EmployeeApplication.addAllEmployees();
		
		 Map<Integer,String> idAndNames= allEmployees 
		           .stream()
		  
		           .collect(Collectors.toMap(e->e.getId(), e->e.getName()));
		 
		 
		 System.out.println(idAndNames);	
	}
	
	public static void main(String[] args) {
  
		
		StreamApplication application=new StreamApplication();
		application.collectIdAndNames();
		
		
	
	}

}
