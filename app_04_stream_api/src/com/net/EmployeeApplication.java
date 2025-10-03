package com.net;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class EmployeeApplication {
	
	public static List<Employee> addAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Alice", "Female",22, 50000));
        employees.add(new Employee(2, "Bob", "Male", 25,60000));
        employees.add(new Employee(3, "Charlie", "Male",26, 55000));
        employees.add(new Employee(4, "Diana", "Female",20, 70000));
        employees.add(new Employee(5, "Ethan", "Male", 32,52000));
        employees.add(new Employee(6, "Fiona", "Female",35, 65000));
        employees.add(new Employee(7, "George", "Male", 43,48000));
        employees.add(new Employee(8, "Hannah", "Female", 24,62000));
        employees.add(new Employee(9, "Ian", "Male", 45,53000));
        employees.add(new Employee(10, "Julia", "Female",29, 61000));
       
        return employees;
    }
	
	public void getFilterEmployees()
	{
      List<Employee> allEmployees=addAllEmployees();
		
		Stream<Employee> allStreamEmployees=allEmployees.stream();
		Predicate<Employee> salaryCheck=(emp)->emp.getSalary()<=50000;
		
	    Stream<Employee> checkSalaryStream= allStreamEmployees.filter(salaryCheck);
	    List<Employee> listEmployees=checkSalaryStream.toList();
	    
	    //listEmployees.forEach(e->System.out.println(e));
	    
	    
	    allEmployees.stream().filter(e->e.getSalary()<=50000).forEach(e->System.out.println(e));
	}

	/// GET ALL EMPLOYEES NAMES  WHOSE GENDER IS MALE
	
	
	public void getallEmploeesAgeGreater()
	{
	/*	
		List<Employee> allEmployees=addAllEmployees();
		Stream<Employee> streamEmployees=allEmployees.stream();
		Predicate<Employee> checkAgeStream=(e->e.getAge()>=30);
		Function<Employee,String> getNameStream=(e->e.getName());
		
		
	    List<String> getName=streamEmployees.filter(checkAgeStream).map(getNameStream).toList();
	    
	    System.out.println(getName);
	    */
		
		List<Employee> allEmployees=addAllEmployees();
		
	List<String> nameEmployee=	  allEmployees
		          .stream()
		          .filter(e->e.getAge()>=20)
		          .map(e->e.getName()+" "+e.getSalary())
		          
		          .toList();
		
		
		System.out.println(nameEmployee);
		
	
	}
	
	public void getTheCountOfFemaleEmployees()
	{
		
		List<Employee> allEmployees=addAllEmployees();
		
	long countvalue= allEmployees
		   .stream()
		   .filter(e->e.getGender().equalsIgnoreCase("Female"))
		   .count();
		   
		   
	System.out.println(countvalue);
	}
	
	// PRINT ALL EMPLOYEE NAMES
	public void printAllEmpNames()
	{
		List<Employee> allEmployees=addAllEmployees();
		
		allEmployees
		       .stream()
		       .map(e->e.getName())
		       .forEach(e->System.out.println(e));
		
	}
	public static void main(String[] args) {
		
		
		
		
	  EmployeeApplication application=new EmployeeApplication();
	  application.printAllEmpNames();
		

	}

}
