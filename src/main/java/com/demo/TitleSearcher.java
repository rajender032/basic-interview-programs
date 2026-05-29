package com.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TitleSearcher {
	 Map<String, List<String>> anagramGroups = new HashMap<>();

	public static void main(String[] args) {
		
		
		
		List<String> input = Arrays.asList("duel", "dule", "speed", "spede", "deul", "cars");

		for (String title : input) {
            // 1. Convert string to char array and sort it
            char[] chars = title.toLowerCase().toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            System.out.println(sortedKey);
		}
		TitleSearcher searcher = new TitleSearcher();
        System.out.println("Results for 'deul': " + searcher.search("deul"));
        System.out.println("Results for 'spede': " + searcher.search("spede"));

	}

	public List<String> search(String query) {
        if (query == null) return new ArrayList<>();

        // Sort the query using the same logic
        char[] chars = query.toLowerCase().toCharArray();
        Arrays.sort(chars);
        String sortedKey = new String(chars);

        // Return the group or an empty list if not found
        return anagramGroups.getOrDefault(sortedKey, new ArrayList<>());
    }
}
