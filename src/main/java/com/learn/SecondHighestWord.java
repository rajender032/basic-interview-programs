package com.learn;

import java.util.Arrays;

public class SecondHighestWord {

	public static void main(String[] args) {
//		Filter by word(1st part) length > 4
//		- Sort by length of 2nd part desc
//		- Find the second highest word based on above sorted result
//		 Solve using Java Streams API

		String[] strArray = { "POINT,2342342", "POINTS,2341345", "OF,34534345", "VIEWS,2342342223423", "IS,432234",
				"QWERTY,234234222" };
		
	String result =	Arrays.stream(strArray)
		// 1. Filter by 1st part length > 4
		.filter(s -> s.split(",")[0].length()>4)
		// 2. Sort by length of 2nd part (descending)
//		.peek(System.out::println)
		.sorted((s1,s2) -> Integer.compare(s2.split(",")[1].length(), s1.split(",")[1].length()))
		// 3. Skip the first (highest) and take the next
//		.peek(System.out::println)
		.skip(1)
		.peek(System.out::println)
		.map(s -> s.split(",")[0])// Extract only the 'word' part
		.findFirst().orElse("No match Found");
		
	System.out.println("result " + result);

	}

}
