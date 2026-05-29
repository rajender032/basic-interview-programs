package com.learn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8Example {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Java","Python","C++", "C", "AWS","123456");
		
		// filter
		list.stream().filter(s -> s.equals("Java") && s.startsWith("J")).forEach(System.out::println);
		
		Map<String, String> books = new HashMap<>();
		books.put(
		"978-0201633610", "Design patterns : elements of reusable object-oriented software");
		books.put(
		  "978-1617291999", "Java 8 in Action: Lambdas, Streams, and functional-style programming");
		books.put("978-0134685991", "Effective Java");
		
		books.entrySet().stream().map(s -> s.getValue()).forEach(System.out::println);
		
		Map<String, Integer> map = new HashMap<>();
		// map
		list.stream().map(s -> 
			map.put(s, map.getOrDefault(s, 0))
		);
		
		// generate 10 elements
//		Stream.generate(() -> "element").limit(10).forEach(System.out::println);
		
		//
		List<String> list1  = Arrays.asList("a","b","c","d","e");
		List<String> list2 = Arrays.asList("b","c","f");
		
		// Java 8+
		
		list1.stream().filter(list2::contains).forEach(System.out::println);
		
		List<String> list3 = list1.stream().filter( l1 -> list2.contains(l1)).collect(Collectors.toList()); // .toList();
		list3.add("d");//java.lang.UnsupportedOperationException
		System.out.println("list3  ->"+list3);
		
		// Java 5
		list1.forEach( l -> {
			if (list2.contains(l)) {
				System.out.println("XXXX : "+l);
			}
		});
		
	}
}
