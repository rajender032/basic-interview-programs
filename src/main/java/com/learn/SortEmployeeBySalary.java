package com.learn;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmployeeBySalary {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee(101, "John", 50000),
				new Employee(102, "Alice", 70000),
				new Employee(103, "Bob", 45000),
				new Employee(104, "David", 90000),
				new Employee(105, "Smith", 100000));
		
		//Sort List of Employees By Salary
		List<Employee> employeelist = employees.stream()
				.sorted(Comparator.comparingLong(Employee::getSalary).reversed()).collect(Collectors.toList());

		System.out.println(employeelist);
		
	Employee e=	 employees.stream()
			.sorted(Comparator.comparingLong(Employee::getSalary).reversed()).collect(Collectors.toList()).stream().findFirst().orElse(null);
	System.out.println(e);
	}

}
