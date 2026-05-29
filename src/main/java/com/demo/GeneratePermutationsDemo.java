package com.demo;

public class GeneratePermutationsDemo {

	public static void main(String[] args) {
		char[] arr = { 'C', 'V', 'S' ,'K'};
		String.valueOf(arr);
		System.out.println(String.copyValueOf(arr));

//		String str = "CVS";
		
		String str = String.copyValueOf(arr);
		
		generatePermutations(str, "");
	}

	public static void generatePermutations(String str, String result) {
		if (str.length() == 0) {
			System.out.print(result+" ");
			return;
		}

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			String reaming = str.substring(0, i)+str.substring(i+1);
			generatePermutations(reaming, result+ch);
		}
	}
}
