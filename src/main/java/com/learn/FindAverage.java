package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindAverage {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25);
		double avg = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
		System.out.println(avg);
		
		
		String str = "apple banana apple orage banana";
		
		Arrays.stream(str.split("\\s+")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.entrySet().forEach(System.out::println);
	}

}
