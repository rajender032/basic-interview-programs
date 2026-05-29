package com.learn;

import java.util.Scanner;
import java.util.stream.IntStream;

public class CharterPrimeNumberSample {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter start value: ");
		int start = input.nextInt();
		
		System.out.println("Enter end value: ");
		int end = input.nextInt();
		
		input.close();
		
		if(start>end) {
			System.out.println("Error: Start number greather the End number");
			return;
		}
		
		boolean found = false;
		
		for(int  i = start; i<= end; i++) {
			if (isPrime(i)) {
				System.out.println(i+" Prime Number");
				found = true;
			} else
				System.out.println(i+" Not a Prime Number");
		}
		if(!found)
			System.out.print("Not a prime");
		
		// java 8
		IntStream.rangeClosed(start, end).filter(CharterPrimeNumberSample::isPrime).forEach(n -> System.out.println(n+ " "));
		
	}

	private static boolean isPrime(int num) {
		if (num <= 1) return false;

		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0) return false;
		}
		return true;
	}

}
