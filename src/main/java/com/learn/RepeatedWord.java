package com.learn;

import java.util.HashMap;
import java.util.Map;

public class RepeatedWord {

	public static void main(String[] args) throws ClassNotFoundException {
		
		String str = "My Name is Maheshuni Rajender, My Father Name is Maheshuni Maheshuni Mallesham";
		String[] st2 = str.toLowerCase().split("\\s");
		
		Map<String, Integer> map = new HashMap<>();
		for (String st : st2) {
			if (!st.isEmpty()) {
				map.put(st, map.getOrDefault(st, 0)+1);
			}
		}
		
		Class.forName("com.learn.RepeatedWord");
		
		for (Map.Entry<String, Integer> string : map.entrySet()) {
			if (string.getValue()>1) {
				System.out.println("Key: "+string.getKey()+" Value : "+string.getValue());
			}
		}
		
		
		map.forEach((word, count) ->{
			if(count>1)
				System.out.println("Word : "+word+ " Count: "+count);
		});
		
		// java 8
		
		// StackOverflowError example
//		RepeatedWord l= new RepeatedWord();
//		l.m1();
		
		
		String strc = "Welcome to java program";
		
		// Reverse print
		//1
		for(int i = strc.length()-1;i>=0;i--) {
			char c = strc.charAt(i);
			System.out.print(c);
		}
		System.out.println("");
		//2
		StringBuilder sb = new StringBuilder(strc);
		String reverse = sb.reverse().toString();
		System.out.println("Reverse String: "+reverse);
	}

	public void m1() {
	m2();	
	}
	
	public void m2() {
		m1();
	}
}
