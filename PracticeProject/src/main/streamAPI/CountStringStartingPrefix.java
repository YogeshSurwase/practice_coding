package main.streamAPI;

import java.util.Arrays;
import java.util.List;

public class CountStringStartingPrefix {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Amol", "Anil", "Shivam", "Kartik", "Aman","Vipul");
		
		long count = names.stream()
						.filter(name -> name.startsWith("A"))
						.count();
		System.out.println(count);
		
	}
}
