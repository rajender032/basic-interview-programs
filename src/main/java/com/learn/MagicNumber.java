package com.learn;

public class MagicNumber {

	public static void main(String[] args) {
		int num = 163;
	int result =	magicNumber(num);
	if (result ==1) {
		System.out.println("Magic number A found : "+result);
	} else {
		System.out.println("Magic number Not found: "+result);
	}
	}

	private static int magicNumber(int num) {
		int sum = 0;

		while (num > 0) {
			sum = sum+num % 10;
			num = num / 10;
		}
		
		if (sum>9) {
			return magicNumber(sum);
		}
		
		return sum;
	}
}
