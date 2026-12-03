package main.streamAPI;

import java.util.Arrays;
import java.util.List;

public class SumOfNumberInList {
	
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,3,5,6,3,56,33);
		
		int result = numbers.stream()
		.mapToInt(Integer::intValue).sum();
		
		System.out.println(result);
	}
	
	

}
