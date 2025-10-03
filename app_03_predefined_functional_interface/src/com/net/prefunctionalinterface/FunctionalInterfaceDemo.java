package com.net.prefunctionalinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
	
		
		Function<String,Integer> getLength=(String word)->{
			
			return word.length();
		};
		
		
		
		
		Function<String,Character> getFirstCharacter=(String word)->{
			
			
			return word.charAt(1);
		};
		
		Character firstChar=getFirstCharacter.apply("venkat yadav");
		
		
		
		// CHECK THE EMPLOYEE GENDER 
		
		Function<Employee,String> checkGender=(Employee emp)->{
			
			
			String gender=emp.getGender();
			
			return gender;
			
		};
		
		
		// CHECK THE EMPLOYEE MALE OR NOT
		
		Function<Employee,Boolean> maleOrNot=(Employee emp3)->{
			
			return emp3.getGender()=="male";
		};
		
		
		
		// STUDENT SUM OR ALL MARKS
		
		Function<StudentMarks,Integer> sumOfMarks=(studentMarks)->{
			
			return studentMarks.getMathsMarks()+studentMarks.getPhysicsMarks()+studentMarks.getSocialMarks();
		};
		
		// GET ALL MALE EMPLOYEE FROM LIST EMPLOYEES
		
		
		Employee emp=new Employee(1,"mohan","male");
		Employee emp2=new Employee(2,"leela","male");
		Employee emp3=new Employee(3,"venkat","male");
		Employee emp4=new Employee(4,"roja","female");
		Employee emp5=new Employee(5,"swetha","female");
		
	
		List<Employee> listEmployee=new ArrayList<>();
		listEmployee.add(emp);
		listEmployee.add(emp2);
		listEmployee.add(emp3);
		listEmployee.add(emp4);
		listEmployee.add(emp5);
		
		Function<List<Employee>,List<Employee>> getFemaleEmployees=(listEmployees)->{
			
			
			List<Employee> femaleList=new ArrayList<>();
			
			for(Employee emps:listEmployees)
			{
				if(emps.getGender()=="female")
				{
					femaleList.add(emps);
				}
			}
			
			return femaleList;
		};

		
		
		System.out.println(getFemaleEmployees.apply(listEmployee));
		
		

	}

}
