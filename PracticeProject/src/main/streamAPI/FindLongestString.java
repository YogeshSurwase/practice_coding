package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Find the longest string in a list.
public class FindLongestString {
	
	public static void main(String[] args) {
		List<String> words = Arrays.asList("Java", "Stream","API", "Development");
		
		String longestString = words.stream().reduce((word1, word2)-> word1.length()> word2.length()? word1:word2).orElse(null);
		
		System.out.println(longestString);
		
		
	}

}
