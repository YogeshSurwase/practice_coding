package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;

//Find the longest word in a sentence using Streams.
public class FindLongestWordFromSentence {

	public static void main(String[] args) {
		String sentence = "Java Stream API is very powerful";

		String longestWord = Arrays.stream(sentence.split(" "))
			.max(Comparator.comparingInt(String::length))
			.orElseThrow(null);
		
		System.out.println(longestWord); // Output: powerful
	}

}
