package main.streamAPI;

import java.util.*;

//Remove duplicates from a list using distinct().
public class RemoveDuplicatesWithoutCollectors {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,2,4,5,7,8,9);
		
		List<Integer> uniqueNumbers = numbers.stream().distinct().toList();
		
		System.out.println(uniqueNumbers);
	}
}
