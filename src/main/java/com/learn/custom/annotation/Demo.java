package com.learn.custom.annotation;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Demo {

	public static void main(String[] args) {
		int a,b;
		a=b=10;
		System.out.println(a+" "+b);

		int[] arr1 = {10, 20, 30};
		int[] arr2 = {5, 15, 25, 35, 45};
		int output[] = new int[arr1.length + arr2.length];
		int size = 0;
		for (int i = 0; i < arr1.length; i++) {
			output[size++] = arr1[i];
		}
		
		for (int i = 0; i < arr2.length; i++) {
			output[size++] = arr2[i];
		}
//	Output Merged Array = {1, 2, 3, 4, 5, 6, 7, 8}

		System.out.println(Arrays.stream(output).boxed().collect(Collectors.toList()));
		int temp = 0;
		for (int i = 0; i <output.length; i++) {
			for (int j = 1; j < output.length-1; j++) {
				if (output[j] > output[j + 1]) {
					temp = output[j];
					output[j]=output[j+1];
					output[j+1]=temp;
				}
			}

		}
		System.out.println(Arrays.stream(output).boxed().collect(Collectors.toList()));
	}

}
