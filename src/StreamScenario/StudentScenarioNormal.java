package StreamScenario;

import java.util.*;
import java.util.stream.Collectors;

class Student {
    private String firstName;
    private String lastName;
    private String city;
    private double grade;
    private int age;
    private String department;

    public Student(String firstName, String lastName, String city, double grade, int age, String department) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
        this.grade = grade;
        this.age = age;
        this.department = department;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getCity() { return city; }
    public double getGrade() { return grade; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return "Student{" + firstName + " " + lastName + ", city=" + city +
                ", grade=" + grade + ", age=" + age + ", dept=" + department + "}";
    }
}
public class StudentScenarioNormal {
    static void main() {
        List<Student> student = Arrays.asList(
                new Student("Rahul", "Sharma", "Hyderabad", 8.38, 19, "Civil"),
                new Student("Amit", "Verma", "Delhi", 8.4, 21, "IT"),
                new Student("Suresh", "Reddy", "Chennai", 7.5, 20, "Civil"),
                new Student("Kiran", "Patel", "Mumbai", 9.1, 20, "IT"),
                new Student("Arjun", "Naidu", "Bengaluru", 7.83, 20, "Civil")
        );
        //Find students from Hyderabad with a grade greater than 8.0

        List<Student> condition1 = student.stream().filter(stu -> "Hyderabad".equalsIgnoreCase(stu.getCity()) && stu.getGrade() > 8.0).toList();
        System.out.println(condition1);

        //Find the student with the highest grade
        Optional<Student> condition2 = student.stream().max(Comparator.comparingDouble(Student::getGrade));
        condition2.ifPresent(System.out::println);

        //Count the number of students in each department
        Map<String, Long> condition3 = student.stream().collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));
        System.out.println(condition3);

        //Find the average grade per department
        Map<String, Double> condition4 = student.stream().collect(Collectors.groupingBy(Student::getDepartment, Collectors.averagingDouble(Student::getGrade)));
        System.out.println(condition4);

        //List students sorted by age and then by grade
        List<Student> condition5 = student.stream().sorted(Comparator.comparingInt(Student::getAge).thenComparing(Student::getGrade)).toList();
        System.out.println(condition5);

        String studentNames = student.stream().map(Student::getFirstName).collect(Collectors.joining(","));
        System.out.println(studentNames);


        boolean allAbove18 = student.stream()
                .allMatch(s -> s.getAge() > 18);

        System.out.println("Are all students above 18? " + allAbove18);

        //Department with most students
        Optional<String> output = student.stream().collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);

        System.out.println("Department with most students " + output);

        //Divide students into those who have grades above 8.0 and below
        List<Student> above = student.stream().filter(s-> s.getGrade()>8.0).toList();
        List<Student> below = student.stream().filter(s-> s.getGrade()<8.0).toList();
        System.out.println("Above 8.0: " + above);
        System.out.println(" below : " + below);


        //the student with the longest full name
        Optional<Student>  ss = student.stream().max(Comparator.comparingInt(s-> (s.getFirstName() + s.getLastName()).length()));
         ss.ifPresent(

                         s->{
                             String fullName = s.getFirstName() + " " + s.getLastName()   ;
                             System.out.println(fullName);
                         }

                 );

    }

}