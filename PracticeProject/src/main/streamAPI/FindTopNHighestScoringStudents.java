package main.streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//From a list of students, find the top 3 by score.
public class FindTopNHighestScoringStudents {

	public static void main(String[] args) {
		List<Student> students = Arrays.asList(
				new Student("Yogesh", 31), 
				new Student("Nagesh", 36),
				new Student("Yogini", 33), 
				new Student("Pooja", 25), 
				new Student("Priya", 33));
		
		List<String> topStudents = students.stream()
			.sorted(Comparator.comparingInt((Student s) -> s.score).reversed())
			.limit(3)
			.map(s -> s.name)
			.toList();
		
		System.out.println(topStudents);   //[Nagesh, Yogini, Priya]
		
	}
}

class Student {
	String name;
	int score;

	Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
}
