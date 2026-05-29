package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalaryRangeGrouping {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee("Shiva", 45000),
				new Employee("Charlie", 120000),
				new Employee("Frank", 105000),
				new Employee("Alian", 65000),
				new Employee("Bob", 78000),
				new Employee("Rajender", 175000),
				new Employee("Harish", 30000)
					);
		
			Map<String, List<Employee>> employeessal = employees.stream().collect(Collectors.groupingBy(
					e -> {
						if(e.getSalary()<50000) return "LOW";
						if(e.getSalary()>50000 &&(e.getSalary()<100000)) return "MEDIUM";
						else return "HIGH";
						
					}
					 ));
		
			System.out.println(employeessal);
	}

}
