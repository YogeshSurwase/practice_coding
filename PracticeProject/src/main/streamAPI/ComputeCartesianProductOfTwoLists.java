package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Compute the Cartesian product of two lists of integers.
public class ComputeCartesianProductOfTwoLists {

	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,3);
		List<Integer> list2	= Arrays.asList(4,5);
		
		List<String> cartesionProduct = list1.stream().flatMap(i -> list2.stream().map(j -> "(" +i + ","+j+")"))
			.toList();
		
		System.out.println(cartesionProduct); // Output: [(1,4), (1,5), (2,4), (2,5), (3,4), (3,5)]
	}
}
