package main.streamAPI;

import java.util.Arrays;
import java.util.List;

//Find common elements between two lists.
public class FindCommonElementsBetweenTwoLists {

	public static void main(String[] args) {
		List<Integer> lst1 = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> lst2 = Arrays.asList(3, 4, 5, 6, 7);

		List<Integer> common = lst1.stream()
			.filter(lst2::contains)
			.toList();
		
		System.out.println(common);
	}

}
