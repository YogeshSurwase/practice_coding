package main.streamAPI;

import java.util.List;
import java.util.stream.Stream;

//Generate the first N numbers in the Fibonacci sequence.
public class GenerateFibonacciSequenceUsingStreams {

	public static void main(String[] args) {
		
		int n = 20;
		
		List<Integer> fibonacci = Stream.iterate(new int[] { 0, 1 }, arr -> new int[] { arr[1], arr[0] + arr[1] })
				.limit(n)
				.map(arr -> arr[0])
				.toList();
		
		System.out.println(fibonacci);
	}
}