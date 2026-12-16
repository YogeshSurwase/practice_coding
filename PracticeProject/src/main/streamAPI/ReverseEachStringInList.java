package main.streamAPI;

import java.util.*;

//Reverse each string in a list.
public class ReverseEachStringInList {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("java", "Stream", "API", "Event");

		List<String> reversedWords = words.stream()
				.map(word -> new StringBuilder(word).reverse().toString().toLowerCase()).toList();

		System.out.println(reversedWords);
	}
}
