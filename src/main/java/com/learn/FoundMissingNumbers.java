package com.learn;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FoundMissingNumbers {

	public static void main(String[] args) {
		List<Integer> numumbers = Arrays.asList(2, 4, 1, 3, 10, 9, 7, 8, 9, 10);
		
		int min = Collections.min(numumbers);
		int max = Collections.max(numumbers); //Integer.parseInt(num.get(num.size()-1));
		
		Set<Integer> sortnum = new HashSet<>(numumbers);
		System.out.println(sortnum);
		
		for (int i = min; i < max+1; i++) {
			if (!sortnum.contains(i)) {
				System.out.println("====== : "+i);
			}
		}
	
		List<Integer> missingNum = IntStream.rangeClosed(min, max)
				.boxed()
				.filter(n -> !sortnum.contains(n))
				.collect(Collectors.toList());//.toList();
		System.out.println("XXX : "+missingNum);
	}

}
