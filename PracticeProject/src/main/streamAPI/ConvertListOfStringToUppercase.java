package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ConvertListOfStringToUppercase {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("java", "stream", "api");
		
		List<String> results = names.stream()
										.map(String :: toUpperCase)
										.sorted(Comparator.reverseOrder())
										.toList();
		
		System.out.println(results);
	}

}
