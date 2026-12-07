package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Given a list of lists, flatten it into a single list.
public class FlattenListOfLists {

	public static void main(String[] args) {
		List<List<Integer>> listOfLists = Arrays.asList(
				Arrays.asList(1,2,3,4),
				Arrays.asList(5,6,7),
				Arrays.asList(8,9)				
				);
	
		List<Integer> flatMap = listOfLists.stream()
									.flatMap(List::stream)
									.collect(Collectors.toList());
		
		System.out.println(flatMap);
	}
}
