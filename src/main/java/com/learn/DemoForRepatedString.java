package com.learn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DemoForRepatedString {

	public static void main(String[] args) {

		String str = "This just serves as a hint for the actual transaction subsystem it will not necessarily cause failure of write access attempts. A transaction manager which cannot interpret the read-only hint will not throw an exception when asked for a read-only transaction.";

		String[] sb = str.toLowerCase().replace(".", "").split("\\s+");
		Map<String, Integer> map = new HashMap<>();

		// java 5
		for (String string : sb) {

			if (!string.isEmpty()) {
				map.put(string, map.getOrDefault(string, 0) + 1);
			}
		}

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + " : " + entry.getValue());
			}
		}

		// java8+
		List<String> list = Arrays.stream(str.toLowerCase().replace(".", "").split("\\s+")).collect(Collectors.toList());// .toList();

		Map<String, Integer> wordCount = list.stream()
				.collect(Collectors.toMap(Function.identity(), word -> 1, Math::addExact));
		System.out.println("wordCount : " + wordCount);

		// OR

		Map<String, Long> wordCount2 = list.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		for (Map.Entry<String, Long> entry : wordCount2.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + " : " + entry.getValue());
			}
		}

		// OR
		Map<String, Integer> wordCountMerge = new HashMap<>();
		for (String word : sb) {
			wordCountMerge.merge(word, 1, Integer::sum);
		}
		
		System.out.println(wordCountMerge);
	}
	
}
