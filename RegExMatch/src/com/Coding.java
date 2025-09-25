package com;

import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Coding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "aaabbccca";
		//1.convert string to group of cars
		String res = a.chars().mapToObj(s -> (char)s)
		//2.group the characters and count there occurance
		.collect(Collectors.groupingBy(c -> c))
		.entrySet().stream()
		.map(c -> c.getValue().size()+" : "+c.getKey()).collect(Collectors.joining());
		
		//System.out.println(res);
		String k = "aabbac";
		k.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet()
				.stream().filter(c -> c.getValue() == 1).map(ka -> ka.getKey()).forEach(l -> System.out.println(l));
		
		int[] arr = {1,2,3,4,5};
		System.out.println(IntStream.of(arr).sum());
		System.out.println(Arrays.stream(arr).sum());
		int num = Arrays.stream(arr).sorted().distinct().skip(1).findFirst().orElse(-1);
		int num2 = Arrays.stream(arr).distinct().boxed().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(-1);
		System.out.println(num2);
		

	}

}
