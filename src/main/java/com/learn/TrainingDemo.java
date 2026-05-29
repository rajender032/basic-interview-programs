package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TrainingDemo {

	public static void main(String[] args) {
		System.out.println("Try programiz.pro");
		List<Integer> list = Arrays.asList(1, 2, 3, 5, 6, 9, 9, 9, 9);
		List<Integer> list2 = Arrays.asList(2, 5, 4, 7);

		list.stream().filter(list2::contains).forEach(System.out::println);
		
		Map<Integer, Long> map1 = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		map1.entrySet().stream().filter(k -> k.getValue()>1).forEach(System.out::println);
		// Map<String,Integer> map = new HashMap<>();

		// list.stream().map(i -> i*i*i).filter(a -> a>50).forEach(System.out::println);

		String str = "My Name is Maheshuni Rajender, My Father Name is Maheshuni Maheshuni Mallesham";

		List<String> strlist = Arrays.asList(str.toLowerCase().split("\\s+"));

		Map<String, Long> map = strlist.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		// Find the entry with the highest count
		Map.Entry<String, Long> mostFrequentWord = map.entrySet().stream().max(Map.Entry.comparingByValue()).get();

		System.out.println(mostFrequentWord.getKey() + "  " + mostFrequentWord.getValue());
		
	}

}
