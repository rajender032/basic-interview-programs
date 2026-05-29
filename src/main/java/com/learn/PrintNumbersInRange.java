package com.learn;

import java.util.stream.IntStream;

public class PrintNumbersInRange {

	public static void main(String[] args) {
		int i =20, j=15;
		int smallNum = Math.min(i, j);
		int largeNum = Math.max(i, j);
		
		for(int k =smallNum; k<=largeNum; k++)
				System.out.print(k+" ");
		
		// java 8
		IntStream.rangeClosed(smallNum, largeNum).forEach(System.out::println);
		
	}

}
