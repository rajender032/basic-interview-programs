package com.demo;

import java.util.List;

public class FindAverage {

	public static void main(String[] args) {

		List<Integer> numbers = List.of(5, 10, 15, 20, 25);
		double avg = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);

		System.out.println("Average :" + avg);
		
		//
		System.out.println(10+20+"Hello");
		System.out.println("Hello"+20+10);
	}

}
