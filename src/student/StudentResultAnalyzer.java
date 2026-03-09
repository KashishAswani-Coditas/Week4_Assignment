package student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class StudentResultAnalyzer {
    public static void run() {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 80));
        students.add(new Student("Priya", 95));
        students.add(new Student("Amit", 60));
        students.add(new Student("Sneha", 70));

        Student topper = students.stream()
                .max(Comparator.comparing(Student::marks))
                .orElse(null);

        Student lowest = students.stream()
                .min(Comparator.comparing(Student::marks))
                .orElse(null);

        System.out.println("Topper: " + topper);
        System.out.println("Lowest Score: " + lowest);

        System.out.println("\nReversed List:");

        students.reversed().forEach(System.out::println);
    }
}
