package com.demo;

import java.util.stream.Stream;

public class StreamTrick {

	public static void main(String[] args) {
		Stream<Integer> s = Stream.of(1,2,3,4);
		s.forEach(System.out::println);
		//s.forEach(System.out::println); //Throw java.lang.IllegalStateException: stream has already been operated upon or closed
		
	}

}
