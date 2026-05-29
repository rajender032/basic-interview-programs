package com.learn;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DistinctChars {

	public static void main(String[] args) {
		String input = "programming";
		String distinctcharacter = input.chars().distinct().mapToObj(c -> String.valueOf((char) c)).sorted()
				.collect(Collectors.joining(","));
		System.out.println(distinctcharacter);

		// OR
		String s = Arrays.stream(input.split("")).distinct().sorted().collect(Collectors.joining(","));
		
		String[] arr = input.split("");
		Arrays.stream(arr).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream()
		.filter(n -> n.getValue()>1)
		.forEach(System.out::println);
	}

}
