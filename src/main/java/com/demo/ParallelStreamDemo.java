package com.demo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class ParallelStreamDemo {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		numbers.parallelStream().map(i -> i*2).forEach(System.out::println);
		
//		numbers.stream().map(i -> i*2).forEach(System.out::println);
		int sum = numbers.stream().mapToInt(i -> i).sum();
		System.out.println("Sum ="+sum);
		
//		IntStream range = 
//				IntStream.rangeClosed(1, 9).parallel().forEach(System.out::println);
				
		IntStream.rangeClosed(1, 9).forEach(System.out::println);
		
	}

}
