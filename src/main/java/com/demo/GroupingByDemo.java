package com.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.learn.Employee;

public class GroupingByDemo {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee("Alice", "HR", 3000),
				new Employee("Bob", "IT", 4000),
				new Employee("Charle", "HR", 3500),
				new Employee("Dave", "IT", 4500),
				new Employee("Eve", "Finance", 5000));

		// grouping by deptno
		Map<String, List<Employee>> deptno = employees.stream().
				collect(Collectors.groupingBy(Employee::getDeptNo));

		System.out.println(deptno);

		deptno.forEach((dept, employeeList) ->{
			System.out.println("Department: "+dept);
			employeeList.forEach(System.out::println);
		});
	}

}
