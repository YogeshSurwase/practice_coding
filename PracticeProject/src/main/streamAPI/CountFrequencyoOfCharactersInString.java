package main.streamAPI;

import java.util.Map;
import java.util.stream.Collectors;

// Count the frequency of each character in a string.
public class CountFrequencyoOfCharactersInString {
	
	public static void main(String[] args) {
		String input = "success";
		
		Map<Character, Long> frequency = input.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		
		System.out.println(frequency);
	}
	

}
