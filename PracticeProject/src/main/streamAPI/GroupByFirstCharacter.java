package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group a list of strings by their first character.
public class GroupByFirstCharacter {
	public static void main(String[] args) {

		List<String> words = Arrays.asList("apple", "banana", "avocado", "blueberry", "cherry");

		Map<Character, List<String>> groupByFirstChar = words.stream()
				.collect(Collectors.groupingBy(word -> word.charAt(0)));
		
		System.out.println(groupByFirstChar); //{a=[apple, avocado], b=[banana, blueberry], c=[cherry]}
		
	}

}
