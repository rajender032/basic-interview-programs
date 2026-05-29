package com.learn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GetDistinctCharDemo {

	public static void main(String[] args) {
		String myString = "abcdABCDabcdh";
		
		String[] sarr = myString.toLowerCase().split("");
		System.out.println(Arrays.toString(sarr));
		
//		Arrays.stream(sarr).sorted().distinct().forEach(System.out::println);
		
		Map<String, Long> map = new HashMap<>();
		
		for(String str: sarr) {
			map.put(str, map.getOrDefault(str, 0L)+1);
		}
		System.out.println(map);
		
		List.of(sarr);
		// Java 8
		Map<String, Long> wordCount = Arrays.stream(sarr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		wordCount.entrySet().stream().filter(key -> key.getValue()==1).forEach(System.out::println);
	
//		Arrays.stream(sarr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(key -> key.getValue()==1).forEach(System.out::println);
	}

}
