package com.demo;

import java.util.Arrays;
import java.util.Comparator;

public class MinCharacterStringDemo {

	public static void main(String[] args) {
		String[] str = { "flower", "fly", "flighte"};

		String minStr = str[0];

		System.out.println();
		for (int i = 0; i < str.length; i++) {
			if (str[i].length() < minStr.length()) {
				minStr = str[i];
			}
		}
		System.out.println("Minimum char string : " + minStr);

		// Java 8
		String minString = Arrays.stream(str).min(Comparator.comparingInt(String::length)).orElse("");
		System.out.println("Minimum char string Java 8 : " + minString);
	}

}
