package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple","bat","ball","cat","banana","dog","goat");
		
		// Group a list of words by their length using streams
		Map<Integer, List<String>> result = words.stream()
				.collect(Collectors.groupingBy(String::length));
		
		System.out.println(result);
		
		// OR
		Map<String, Integer> output = words.stream()
				.collect(Collectors.toMap(word -> word, word -> word.length()));
		
		System.out.println(output);
	}

}
