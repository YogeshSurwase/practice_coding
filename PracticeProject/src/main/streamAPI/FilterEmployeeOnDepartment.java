package main.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FilterEmployeeOnDepartment {
	public static void main(String[] args) {
		
		List<Employee> employees = Arrays.asList( 
				new Employee(1, "Amit", "Tech", 25),
				new Employee(2, "Neha", "HR",30),
				new Employee(3, "Rahul", "Tech",30),
				new Employee(4, "Priya", "Finance",30),
				new Employee(5, "Vikas", "Tech",35),
				new Employee(6, "Sneha", "Marketing",30),
				new Employee(7, "Arjun", "Tech",26)
				);
				
		employees.stream()
					.filter((emp)-> emp.getDepartment().equals("Tech"))
					.map((emp)-> emp.getName())
					.forEach(name -> System.out.println(name));
		Function<Employee, Integer> f1 = (emp)-> emp.getId();
		
		Function<Employee, String> f2 = (emp)-> emp.getName();
		
		Map<Integer, String> empMap = employees.stream().collect(Collectors.toMap(f1, f2));
		
		System.out.println(empMap);
	
	}

}

