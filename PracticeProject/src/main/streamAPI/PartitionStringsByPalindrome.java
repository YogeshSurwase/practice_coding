package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Partition strings into palindromes and non-palindromes.
public class PartitionStringsByPalindrome {

	public static void main(String[] args) {
		
		List<String> words  = Arrays.asList("level", "reder", "Java", "Stream");
		
		Map<Boolean, List<String>> partitioned = words.stream()
				.collect(Collectors.partitioningBy(word -> word.equals(new StringBuilder(word).reverse().toString())));
		
		System.out.println(partitioned);
		
	}
}
