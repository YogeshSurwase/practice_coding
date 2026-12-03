package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class RemoveNullValues {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Java", null, "Stream", null, "API");
		
		List<String> result = names.stream().filter(Objects:: nonNull).toList();
		
		System.out.println(result);
	}
}
