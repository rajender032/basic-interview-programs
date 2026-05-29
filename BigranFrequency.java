package com.demo;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class BigranFrequency {

	public static void main(String[] args) {

		String paragraph = "Java is great and java is fun. Java is powerful";
		
		String[] words = paragraph.toLowerCase().replaceAll("[^a-z\\s]", "").split(" ");

		List<String> list = IntStream.range(0, words.length-1)
				.mapToObj(i -> words[i] + "\s" + words[i+1]).collect(Collectors.toList());
		
		System.out.println(Stream.of(words).collect(Collectors.toList())+ " "+list);
		System.out.println("");
		Map<String, Long> wordCount = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(wordCount);
				
	}
	

}
