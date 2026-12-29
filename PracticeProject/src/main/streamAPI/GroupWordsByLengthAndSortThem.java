package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group words by their length and sort each group alphabetically.
public class GroupWordsByLengthAndSortThem {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("java", "stream", "api", "example", "code", "test");

		Map<Integer, List<String>> groupedAndSorted = words.stream().collect(Collectors.groupingBy(String::length,
				Collectors.collectingAndThen(Collectors.toList(), 
						list -> list.stream().sorted().toList()
						)));
		
		System.out.println(groupedAndSorted);  // {3=[api], 4=[code, java, test], 6=[stream], 7=[example]}
	}
}
