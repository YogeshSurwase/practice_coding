package main.streamAPI;

import java.util.Optional;

public class FindFirstNonRepeatingChar {

	public static void main(String[] args) {
		
		String str = "swiss";
		
			Optional<Character> result = str.chars()
			.mapToObj( c -> (char) c)
			.filter( c -> str.indexOf(c)==str.lastIndexOf(c) )
			.findFirst();
		
		System.out.println(result.get());
		                                
		
		
	}
}
