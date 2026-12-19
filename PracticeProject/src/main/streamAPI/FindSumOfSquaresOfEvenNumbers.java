package main.streamAPI;

import java.util.Arrays;
import java.util.List;

public class FindSumOfSquaresOfEvenNumbers {

	public static void main(String[] args) {
		List<Integer> numbers= Arrays.asList(1, 2, 3, 4, 5, 6);
		
		int sumOfSqueres = numbers.stream()
				.filter(n -> n%2 ==0)
				.mapToInt( n-> n*n)
				.sum();
		System.out.println(sumOfSqueres);
	}
}
