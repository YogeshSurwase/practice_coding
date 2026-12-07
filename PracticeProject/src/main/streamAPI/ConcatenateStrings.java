package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Concatenate all strings in a list into a single string.
public class ConcatenateStrings {
	
	public static void main(String[] args) {
	
		List<String> words = Arrays.asList("String", "API" , "is", "powerful");
		
		String concatenated = words.stream()
										.reduce("", (s1, s2)-> s1+" "+s2)
										.trim();
		
		System.out.println(concatenated);
	}

}
