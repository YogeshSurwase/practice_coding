package main.streamAPI;

import java.util.List;

//Find all non-repeating characters in a string.
public class FindNonRepeatingCharactersInString {
	
	public static void main(String[] args) {
		
		String word = "swiss";
		
		List<Character> nonRepeating = word.chars().mapToObj(c-> (char) c)
			.filter(c -> word.chars().filter(ch -> ch == c).count() == 1)
			.toList();
		
		System.out.println(nonRepeating); // output = [w, i]
	}

}
