package com.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Example {

	public static void main(String[] args) {
		String str = "JAVA PYTHON JAVA C JAVA PYTHON";
		
		List<String> arr = List.of(str.split("\\s+"));//Arrays.asList(str.split("\\s+"));
		
		Map<String, Long> map=arr.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.print(map);
		
		//fat jar vs thinjar
		//orElse vs orElseGet in Optional class 
		
		System.out.println("");
		Optional<String> option = Optional.of("A value");
		
		Example e = new Example();
		
		String result1  = option.orElse(e.method1());
		System.out.println("Response result1 : "+result1);
		
		String result2 = option.orElseGet(() -> e.method1());
		System.out.println("Response result2 : "+result2);
		
		Stream<Integer> stream = Stream.of(1,2,3,4,5,6);
		
		stream.forEach(System.out::println);
//		stream.forEach(System.out::println); // Exception java.lang.IllegalStateException: stream has already been operated upon or closed
		
		
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		System.out.println(list);
		
		list.remove(0);
		
		System.out.println(list);
		
	}

	public String method1() {
		System.out.println("Goog to Know");
		return "";
	}
}
