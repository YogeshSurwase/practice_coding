package main.streamAPI;

import java.util.Map;
import java.util.stream.Collectors;

//Find the most frequent character in a string.
public class FindMostFrequentCharacterInString {

	public static void main(String[] args) {
		String word = "success";

		Character mostFrequent = word.chars().mapToObj(c -> (char) c)
					.collect(Collectors.groupingBy(c -> c, Collectors.counting()))
					.entrySet()
						.stream()
							.max(Map.Entry.comparingByValue())
							.map(Map.Entry::getKey)
							.orElseThrow();
		System.out.println(mostFrequent);
	}
}
