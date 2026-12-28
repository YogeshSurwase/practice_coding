package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//From a list of employees, find the highest-paid employee in each department.
public class FindEmployeesWithHighestSalaryInEachDepartment {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee(1, "yogesh", "IT", 31, 35000),
				new Employee(2, "nagesh", "HR", 36, 65000), 
				new Employee(3, "priyaka", "Finance", 34, 45000),
				new Employee(4, "yogini", "HR", 33, 25000), 
				new Employee(5, "pooja", "IT", 25, 80000));

		Map<String, String> highestPaid = employees.stream()
			.collect(Collectors.groupingBy(e -> e.department, 
					Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(e -> e.salary)), 
							emp -> emp.get().name)));

		System.out.println(highestPaid);  // {Finance=priyaka, HR=nagesh, IT=pooja}
	}
}
