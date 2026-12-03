package main.streamAPI;

import java.util.Arrays;
import java.util.List;

public class SumOfElements {
	
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,232,4,5);
		
		Integer results =  numbers.stream().reduce (0, (a, b) -> a+b);
		System.out.println(results);
		
	}

}
