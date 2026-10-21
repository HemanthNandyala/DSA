package StreamsProblems;

import java.util.Arrays;
import java.util.List;

record Student(
        String firstName,
        String lastName,
        String city,
        double grade,     // GPA / Grade Points (double)
        int age,
        String department
) {}

public class StudentScenario {
    static void main() {
        List<Student> student = Arrays.asList(
                new Student("Rahul", "Sharma", "Hyderabad", 8.38, 19, "Civil"),
                new Student("Amit", "Verma", "Delhi", 8.4, 21, "IT"),
                new Student("Suresh", "Reddy", "Chennai", 7.5, 20, "Civil"),
                new Student("Kiran", "Patel", "Mumbai", 9.1, 20, "IT"),
                new Student("Arjun", "Naidu", "Bengaluru", 7.83,20, "Civil")
        );

        //Find students from Hyderabad with a grade greater than 8.0
        List<Student> condition1 = student.stream().filter(s->"Hyderabad".equalsIgnoreCase(s.city()) && s.grade()>8.0).toList();
        System.out.println("students from Hyderabad with a grade greater than 8.0 :" + condition1);
    }
}