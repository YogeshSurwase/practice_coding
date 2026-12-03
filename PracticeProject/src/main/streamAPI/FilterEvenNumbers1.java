package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNumbers1 {
	
	public static void main(String[] args) {
		List<Integer> numberlist = Arrays.asList(1,2,23,14,5,86,7,58,12);
		
		
		List<Integer> results = numberlist.stream().filter(num-> num%2 == 0).toList();
		
		 System.out.println(results);

		 List<Integer> results1 = numberlist.stream().filter(num-> num%2 == 0)
				 .collect(Collectors.toList());
		 System.out.println(results1);
	}
}