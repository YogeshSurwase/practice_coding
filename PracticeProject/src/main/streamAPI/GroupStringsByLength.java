package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors; 

public class GroupStringsByLength {
	
	public static void main(String[] args) {
		
		List<String> words = Arrays.asList("API", "Java", "Stream", "Code", "Fun");
		
		Map<Integer, List<String>> groupByLength = words.stream().collect(Collectors.groupingBy(String::length));
		
		System.out.println(groupByLength);
	}

}
