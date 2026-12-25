package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Find the median of a list of integers.
public class FindMedianOfListIntegers {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(3,1,4,2,5);
		
		List<Integer> sorted = numbers.stream().sorted().toList();
		
		double median = (sorted.size()%2 == 0) 
				? (sorted.get(sorted.size()/2 -1) + sorted.get(sorted.size()/2))/2.0 
						: sorted.get(sorted.size()/2 );
		
		System.out.println(median); //3.0

	}
}
