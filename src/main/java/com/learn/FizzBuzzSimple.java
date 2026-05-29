package com.learn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FizzBuzzSimple {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(3,4,5,6,7,8,9,12,14,15,18);
		
		Map<String, List<Integer>> output = new HashMap<>();
		List<Integer> fizzNum = new ArrayList<>();
		List<Integer> buzzNum = new ArrayList<>();
		for (Integer num : numbers) {
			if (num%3 == 0) {
				fizzNum.add(num);
				output.put("FIZZ", fizzNum);
			}
			else {
				buzzNum.add(num);
				output.put("BUZZ", buzzNum);
			}
		}
		output.entrySet().forEach(System.out::println);
		
		// java 8
		Map<String, List<Integer>> result = numbers.stream()
		.collect(Collectors.groupingBy(n -> {
			if (n % 3 == 0)
				return "FIZZ";
			else
				return "BUZZ";
		}));
		
	System.out.println(result);
	
	}

}
