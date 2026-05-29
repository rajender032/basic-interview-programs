package com.demo;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EvenSumExample {

	public static void main(String[] args) {
		List<Integer> listofNums = List.of(2, 3, 4, 5, 6, 7, 8, 9);

		int sum = listofNums.stream().filter(num -> num % 2 == 0).reduce(0,
				(accumulator, element) -> accumulator + element);
		
		System.out.println("With out using sum() :"+sum);

		int evenSum = listofNums.stream().filter(num -> num % 2 == 0).mapToInt(Integer::intValue).sum();

		System.out.println("With using sum(): " + evenSum);

		IntStream intStream = listofNums.stream().filter(num -> num % 2 == 0).mapToInt(Integer::intValue);
		intStream.forEach(System.out::println);
		List<Integer> list = listofNums.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());
		System.out.println("List : "+list);
	}

}
