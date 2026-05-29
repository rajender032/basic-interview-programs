package com.demo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MoveZerosEndPositionDemo {

	public static void main(String[] args) {
		int[] arr = { 5, 0, 5, 6, 0, 2, 0, 3, 0 };

		int insertPos = 0;

		// Step 1: Shift non-zero values to the front
		for (int i : arr) {
			if (i != 0) {
				arr[insertPos++] = i;
			}
		}

		System.out.println(insertPos + " " + arr.length);
		// Step 2: Fill the remaining positions with zeros
		while (insertPos < arr.length) {
			arr[insertPos++] = 0;

		}
		System.out.println("Old Program : " + Arrays.toString(arr));

		//Java 8
		int[] result = IntStream.concat(Arrays.stream(arr).filter(n -> n != 0), Arrays.stream(arr).filter(n -> n == 0))
				.toArray();
		System.out.println("Modern Program : " + Arrays.toString(result));
		
		List<Integer> input = Arrays.asList(1, 0, -3, 0, 5, -2, 0, 8, 0, -1);
		
		List<Integer> output = Stream.concat(input.stream().filter(n -> n!=0), input.stream().filter(n-> n==0)).collect(Collectors.toList());
		
		System.out.println("Java 8 List of numbers : "+output);
	}

}
