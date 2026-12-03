package main.streamAPI;

import java.util.Arrays;
import java.util.List;

public class StringMatchesContains {

	public static void main(String[] args) {
		List<String> strings = Arrays.asList("Java", "Stream API", "Lambda");
		
		boolean matchContains = strings.stream().anyMatch(s -> s.contains("API"));
		
		System.out.println(matchContains);
	}
}
