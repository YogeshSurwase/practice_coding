package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Find the 3rd largest element in a list.
public class FindNthLargestElementInList {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10,55, 20, 50, 30, 40, 50);

		Integer nthLargest = numbers.stream().sorted(Comparator.reverseOrder()).distinct().skip(2).findFirst()
				.orElseThrow();

		System.out.println(nthLargest);
	}
}
