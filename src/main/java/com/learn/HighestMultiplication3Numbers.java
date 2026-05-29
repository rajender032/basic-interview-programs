package com.learn;

import java.util.Arrays;

public class HighestMultiplication3Numbers {

	public static void main(String[] args) {
		int[] arr = { 3, 7, 1, -3, 0, -8, 2, 5 };
		int size = arr.length;
		Arrays.sort(arr);
		System.out.println("After sorting array " + Arrays.toString(arr) + "  " + arr[arr.length - 1]);
		int cal1 = arr[size - 1] * arr[size - 2] * arr[size - 3];

		int cal2 = arr[0] * arr[1] * arr[size - 1];

		System.out.println(Math.max(cal1, cal2));
	
	}
}
