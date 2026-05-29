package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupCharacters {

	public static void main(String[] args) {
		List<Character> chars = Arrays.asList('A','b','3','Z','x','#','7','m','@');
		
		/* DIGIT -> [3,7], 
		 * UPPERCASE -> [A,B,Z],
		 * LOWERCASE ->[b,x,m],
		 * OTHER -> [#, @]
		 */
		
		Map<String, List<Character>> find = chars.stream().collect(Collectors.groupingByConcurrent(
				ch -> {
					if(Character.isUpperCase(ch)) return "UPPER";
					if(Character.isLowerCase(ch)) return "LOWER";
					if(Character.isDigit(ch)) return "DIGIT";
					else return "OTHER";
				}
				));
		
		System.out.println(find);
		
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		Optional<Integer> sum1 = list.stream().filter(n -> n%2==0).reduce(Integer::sum);
		System.out.println(sum1.get());
		
		// OR 
		Integer sum = list.stream().filter(n -> n%2==0).reduce(0, (a,b) -> a+b);
		
		System.out.println(sum);
	}

}
