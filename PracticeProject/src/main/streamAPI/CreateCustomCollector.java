package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CreateCustomCollector {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Java", "Stream", "API", "Microservices");

		String joined = words.stream().collect(Collectors.joining(", "));
		
		System.out.println(joined);
	}

}
