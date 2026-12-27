package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

//Compute the running sum of a list of Integers.
public class ComputeRunningSum {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

		List<Integer> runningSum = IntStream.range(0, numbers.size())
				.mapToObj(i -> numbers.subList(0, i + 1).stream().mapToInt(Integer::intValue).sum()).toList();

		System.out.println(runningSum); // output = [1,3,6,10,15]
	}
}
