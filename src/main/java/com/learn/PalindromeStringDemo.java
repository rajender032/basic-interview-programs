package com.learn;

public class PalindromeStringDemo {

	public static void main(String[] args) {
		String input = "aba";
		StringBuilder sb = new StringBuilder();
		for (int i = input.length() - 1; i >= 0; i--) {
			char ch = input.charAt(i);
			sb.append(ch);
		}

		if (input.equalsIgnoreCase(sb.toString())) {
			System.out.println("Input is Palindrome");
		} else
			System.out.println("Input is not palindrome");
	}

}
