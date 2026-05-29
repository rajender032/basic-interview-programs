package com.learn;

import java.math.BigInteger;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class CharterRangeManagerSample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		try {
			System.out.println("Enter start of range: ");
			long start = scanner.nextLong();

			System.out.println("Enter end of range: ");
			long end = scanner.nextLong();

			System.out.println("Inclusive start? (true/false): ");
			boolean incStart = scanner.nextBoolean();

			System.out.println("Inclusive end? (true/false):  ");
			boolean incEnd = scanner.nextBoolean();

			BigInteger result = calculateRangeSum(start, end, incStart, incEnd);
			System.out.println("Range :" + (incStart ? "[" : "(") + start + ", " + end + (incEnd ? "]" : ")"));
			System.out.println("Sum of integers : " + result);

		} catch (Exception e) {
			// TODO: handle exception
		} finally {
			scanner.close();
		}

	}

	private static BigInteger calculateRangeSum(long start, long end, boolean incStart, boolean incEnd) {
		long first = incStart ? start : start + 1;
		long last = incEnd ? end : end - 1;

		if (first > last) {
			return BigInteger.ZERO;
		}

		BigInteger a = BigInteger.valueOf(first);
		BigInteger l = BigInteger.valueOf(last);

		BigInteger n = l.subtract(a).add(BigInteger.ONE);

		BigInteger large = n.multiply(a.add(l)).divide(BigInteger.valueOf(2));
		
		// OR
		
		if(!incStart) start++;
		if(!incEnd) end--;
		if(start>end) {
			System.out.println("The start number is greather than end number");
		} else {
			// Logic for large Range
			long count = end - start+1;
			long sum = (count*(start+end))/2;
			System.out.println("SUM: "+sum);
			
			// OR 
			long sum1 = 0;
			for(long i = start; i<=end; i++) {
				sum1 = i+sum1;
			}
			System.out.println("SUM1: "+sum1);
			
			// Java8
			long longSum = LongStream.rangeClosed(start, end).boxed().mapToLong(Long::longValue).sum();
			// OR LongStream.rangeClosed(start, end).boxed().reduce(0L, (aL,bL)->aL+bL);
			System.out.println("Java8 "+longSum);
			long value = LongStream.rangeClosed(start, end).boxed().reduce(0l, (al, b) -> al + b);
			System.out.println("Value : "+value);
		}
		
		
		
		return large;
	}

}
