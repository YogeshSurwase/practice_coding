package main.streamAPI;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Generate a pyramid of numbers using Streams.
public class GeneratePyramidPattern {
	
	public static void main(String[] args) {
		int levels =5;
		
		List<String> pyramid = IntStream.rangeClosed(1, levels)
				.mapToObj(i -> " ".repeat(levels - i)
						+ IntStream.rangeClosed(1, i).mapToObj(String::valueOf).collect(Collectors.joining(" ")))
				.collect(Collectors.toList());
		for (String str : pyramid) {
			System.out.println(str);
//		     1
//		    1 2
//		   1 2 3
//		  1 2 3 4
//		 1 2 3 4 5
		}
	}

}
