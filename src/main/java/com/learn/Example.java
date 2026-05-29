package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example {

	public static void main(String[] args) {
//		Employee e = new Employee("name","id"); // Invalid without declaring parameter constructor

		List<Integer> listint = Arrays.asList(1,2,3,4,5);
//		List<Integer> list = listint.stream().filter(a->a>20).collect(Collectors.toList());
//		Stream.of(1,2,3,4,5).map(i-> Math.pow(i, 3)).filter(a->a>20).forEach(System.out::println);
		
		listint.stream().map(i-> Math.pow(i, 3)).filter(a->a>20).forEach(System.out::println);
		System.out.println("===========");
		
		for (Integer i : listint) {
			
			 if((i*i*i)>20) {
				 System.out.println(i);
			 }
		}
		
		List<String> liststr =Arrays.asList("java","spring","boot","java","boot");
		Map<String, Long> wlength = liststr.stream().collect(Collectors.groupingBy(str ->str, Collectors.counting()));				
		wlength.entrySet().stream().filter(m -> m.getValue()>1).forEach(System.out::println);
		
	}

	public void method2(Integer m) {

	}
}
