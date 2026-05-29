package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatternExample {

	public static void main(String[] args) {
		List<List<Integer>> listofLists = Arrays.asList(
				Arrays.asList(1,2,3,4),
				Arrays.asList(5,6),
				Arrays.asList(7,8,9)
				);
		
//		 Java 17  = List<Integer> singleList = listofLists.stream().flatMap(List::stream).toList();
		 List<Integer> singleList = listofLists.stream().flatMap(List::stream).collect(Collectors.toList());
		
		System.out.print(singleList);
		

		method(10,20);
		
	}

	
	public static Integer method(Integer a, Integer b) {
		return a+b;
	}
	
}
