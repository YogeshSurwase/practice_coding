package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Concatenate string in reverse order using reduce.
public class CustomReduceToConcatenateStrings {
	public static void main(String[] args) {
		
		List<String> words = Arrays.asList( "Stream", "API","Java",  "is", "awesome");
		
		String reversedConcatenation = words.stream()
			.reduce((w1 , w2) -> w2+" "+w1)
			.orElse("");
		System.out.println(reversedConcatenation); //awesome is Java API Stream
	}
}