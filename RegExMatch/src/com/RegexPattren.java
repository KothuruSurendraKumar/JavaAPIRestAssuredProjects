package com;

import java.util.Arrays;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RegexPattren {
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "aabbccdde";
		Map<Character, Long> dup = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		dup.entrySet().stream().filter(entry -> entry.getValue() >1).forEach(c ->System.out.println(c.getKey()+" "+c.getValue()));
		dup.entrySet().stream().forEach(c -> System.out.println(c.getKey() +" "+c.getValue()));
		
		String b = "2345123";
		boolean a = b.chars().allMatch(Character::isDigit);
		System.out.println(a);
		
		String d = "swiss";
		Character res = d.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet()
		.stream().filter(c -> c.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);
		System.out.println("non  :"+res);
		
	}

}
