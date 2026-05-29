package com.learn;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CharterEvenOddNumberInput {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter start number: ");
		int start = scanner.nextInt();
		
		System.out.println("Enter last number: ");
		int end = scanner.nextInt();
		
		scanner.close();
		
		if(start<=0 || end<=0) {
			System.out.println("Provided -ve number or Zero");
			return ;
		} else if(start>end) {
			System.out.println("Error: Start value is greater than end value");
			return ;
		}
		
		if(start == end)
			System.out.println("Note: start and end value both are equal");
		
		for(int i = start; i<= end; i++) {
			if(i%2 == 0)
				System.out.println(i+ " Even number");
			else
				System.out.println(i+" Odd Number");
		}
		
		// java 8
		Map<String, List<Integer>> output = IntStream.range(start, end)
				.boxed()
				.collect(Collectors.groupingBy(num -> {
			if (num % 2 == 0)
				return "EVEN";
			else
				return "ODD";
		}));
		
		System.out.println(output);
	}

}
