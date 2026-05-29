package com.learn;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CharterFizzBuzzVariantSample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);

		System.out.println("Enter start number: ");
		int start = scanner.nextInt();
		
		System.out.println("Enter end number: ");
		int end = scanner.nextInt();
		
		scanner.close();
		for(int i = start; i<=end; i++) {
			if(i%3==0 && i%5==0)
				System.out.println(i+ " FIZZBUZZ");
			else if(i%3==0)
				System.out.println(i+" FIZZ");
			else if(i%5==0)
				System.out.println(i+" BUZZ");
			else 
				System.out.println(i);
		}
		
		Map<String, List<Integer>> output=	IntStream.rangeClosed(start, end)
											.boxed().collect(Collectors.groupingBy(num -> {
												if(num%3 == 0 && num%5==0) return "FIZZBUZZ";
												if(num%3 ==0)	return "FIZZ";
												if (num%5 ==0) return "BUZZ";
												else return "OTHER";
												
											}));
		
	System.out.println(output);
		
	}

}
