package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindMaximumNumber {
	
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(23,554,34,55,21);
		
		int result = numbers.stream()
				.max(Integer ::compare)
				.orElseThrow();
		
		System.out.println(result);
	}

}
