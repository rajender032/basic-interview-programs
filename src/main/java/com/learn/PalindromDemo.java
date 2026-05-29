package com.learn;

public class PalindromDemo {

	public static void main(String[] args) {
		
		int number = 121;
		
		if (isPalindromDemo(number)) {
			System.out.println("Palindrom...");
		} else {
			System.out.println("Not Palindrom...");
		}
		
		
	}

	public static boolean isPalindromDemo(int number) {
		int originalNumber = number;
		int reverse = 0;
		int reminder;
		
		while(number>0) {
			reminder = number%10;
			reverse = (reverse*10)+reminder;
			number = number/10;
			System.out.println(reminder+" "+reverse+" "+number);
		}
		return reverse == originalNumber;
	}
}
