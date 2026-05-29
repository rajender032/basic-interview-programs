package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionEvenOdd {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		// Partition numbers in even and odd list
		Map<Boolean, List<Integer>> output = numbers.stream()
				.collect(Collectors.partitioningBy(n -> n % 2 == 0));
		
		System.out.println("Even Numbers:" +output.get(true));
		System.out.println("Odd Numbers:" +output.get(false));
		
		Map<String, List<Integer>> result=	numbers.stream().collect(Collectors.groupingBy(
				n -> {
					if(n%2==0) return "EVEN";
					else return "ODD";
				}
				));
		System.out.println(result);
	}

}
