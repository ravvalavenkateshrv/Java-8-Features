package com.net.preconsumer;

import java.util.function.Consumer;

import com.net.prefunctionalinterface.Employee;

public class ConsumerDemo {

	public static void main(String[] args) {
		
		
		Consumer<Employee> getEmpDetails=(emp)->{
			System.out.println(emp);
		};
		
		
		Employee emp=new Employee(3,"venkat","male",2000);
		
		
		
		Consumer<Employee> welcomeMessage=(emp2)->{
			
			System.out.println("Hi  "+emp2.getName()+"Welcome to the company");
		};
		
		welcomeMessage.accept(emp);

	}

}
