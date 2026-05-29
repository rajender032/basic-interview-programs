package com.learn.custom.annotation;

public class Demo1 {

	public static void main(String[] args) {

		int num = 1638;

		String numstr = String.valueOf(num);
		int sum = magicNumber(numstr);
		System.out.println("Sum:  " + sum);
		if (sum == 1) {
			System.out.println("A");
		}

	}

	private static int magicNumber(String numstr) {
		int sum = 0;
		for (String string : numstr.split("")) {
			sum = sum + Integer.parseInt(string);
		}

		if (String.valueOf(sum).length() > 1) {
			return magicNumber(String.valueOf(sum));
		} else {
			System.out.println("Sum::  " + sum);
		}
		return sum;
	}
}
