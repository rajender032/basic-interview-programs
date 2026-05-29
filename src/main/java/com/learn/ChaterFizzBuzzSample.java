package com.learn;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ChaterFizzBuzzSample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter start number: ");
		int start = scanner.nextInt();
		
		System.out.println("Enter end number: ");
		int end = scanner.nextInt();
		
		scanner.close();
		
		/*
		 * if(start>end) { System.out.println("Start number greater than end number");
		 * return; }
		 */
			
		int min = Math.min(start, end);
		int max = Math.max(start, end);
		
		for(int i = min; i<= max; i++) {
			if(i%3==0)
				System.out.println(i+" FIZZ");
			else
				System.out.println(i+" BUZZ");
		}
		
		// java 8
	Map<String,List<Integer>> result=IntStream.rangeClosed(min, max)
			.boxed()
			.collect(Collectors.groupingBy(num ->
				{
					if(num%3==0) return "FIZZ";
					else return "BUZZ";
				}));
		
	System.out.println(result);
	}
}
