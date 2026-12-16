package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Find all strings that are palindromes in a list.
public class FindAllPalindromicStrings {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("radar", "level", "world", "java");
		
		List<String> palindromes = words.stream()
				.filter(word -> word.equals(new StringBuilder(word).reverse().toString()))
				.toList();
		
		System.out.println(palindromes);
		
		Map<Boolean, List<String>> partitionedPalindromes = words.stream()
				.collect(Collectors.partitioningBy(word -> word.equals(new StringBuilder(word).reverse().toString())));
		
		System.out.println(partitionedPalindromes);
		
	}
}
