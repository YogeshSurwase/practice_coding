package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group employees by department and then by age.
public class CollectNestedMapByGrouping {

	public static void main(String[] args) {
		List<Employee> employees= Arrays.asList(
				new Employee(1,"Yogesh", "IT", 31),
				new Employee(2,"nagesh", "IT", 36),
				new Employee(3,"yogini", "HR", 34),
				new Employee(4,"priya", "HR", 33),
				new Employee(4,"pooja", "HR", 33));
		//Map<String, Map<Integer,List<String>>> grouped =
		
		Map<String, Map<Integer, List<String>>> grouped = employees.stream()
		.collect(Collectors.groupingBy(e-> e.getDepartment(),
				Collectors.groupingBy(e-> e.getAge(),
						Collectors.mapping(e->e.getName(), Collectors.toList()))));
		
		System.out.println(grouped); //{HR={33=[priya, pooja], 34=[yogini]}, IT={36=[nagesh], 31=[Yogesh]}}
		
	}
	
}
