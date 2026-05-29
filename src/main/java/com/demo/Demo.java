package com.demo;

import java.util.Arrays;
import java.util.List;

import com.learn.Employee;

public class Demo {

	String name = "OuterClass";
	
	void run() {
		
		Runnable r = new Runnable(){
			String name ="AnonymousClass";

			@Override
			public void run() {
				System.out.println("this.name = "+this.name);
				
			}
			
		};
		r.run();
		
		Runnable r1 = () -> {
			String name="LambdaExpression";
			System.out.println("this.name Lambda ="+this.name);
		};
		r1.run();
	}
	public static void main(String[] args) {

		new Demo().run();
		
		List<Employee> employees = Arrays.asList(new Employee(1, null, null, 0),
				new Employee(2, null, null, 0),
				new Employee(3, null, null, 0),
				new Employee(4, null, null, 0),
				new Employee(5, null, null, 0),
				new Employee(6, null, null, 0),
				new Employee(7, null, null, 0),
				new Employee(8, null, null, 0));
	}

}
