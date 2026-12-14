package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Convert a list of strings into a map with the string as the key and its length as the value.
public class CollectMapFromList {

	public static void main(String[] args) {
		List<String> words = List.of("Java", "Stream", "API");

		Map<String, Integer> wordLengthMap = words.stream().collect(Collectors.toMap(word -> word, String::length));

		System.out.println(wordLengthMap);
	}
}
