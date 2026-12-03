package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortNumbersReverse {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(543,53,23423,555,443,333,3);
		
		List<Integer> result = numbers.stream()
				.sorted(Comparator.reverseOrder())
				.toList();
		
		System.out.println(result);
		
		List<Integer> result1 = numbers.stream()
				.sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		
		System.out.println(result1);
		
		
		
	}
}
