package StreamScenario;


import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private int age;
    private String gender;

    // No-argument Constructor
    public Employee() {}

    // Parameterized Constructor
    public Employee(String name, String department, int age, String gender) {
        this.name = name;
        this.department = department;
        this.age = age;
        this.gender = gender;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // toString
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, department, age, gender);
    }
}
public class EmployeeScenario {

    static void main() {

        List<Employee> employees = Arrays.asList(
                new Employee("SRK","ECE",31,"Male"),
                new Employee("Salman","CS",44,"Male"),
                new Employee("Katrina","ECE",21,"Female"),
                new Employee("Kareena","CS",34,"Female"),
                new Employee("Hrithik","EEE",30,"Male"),
                new Employee("Aish","EEE",25,"Female")
        );
        //.Find the names of all Employees in the CS department, sorted by age in descending order
      List<String> names =    employees.stream().filter(s -> s.getDepartment()=="CS").
                              sorted(Comparator.comparingInt(Employee::getAge).reversed())
              .map(n -> n.getName()).toList();
        System.out.println(names);

        //Group Employees by department and count how many Employees are in each department
        Map<String,Long> mapp = employees.stream().collect(Collectors.groupingBy(d-> d.getDepartment(), Collectors.counting()));
        System.out.println(mapp);
        //Find the youngest female Employee
        Optional<String> emp = employees.stream().filter(s-> s.getGender()=="Female").min(Comparator.comparingInt(s-> s.getAge())).map(s->s.getName());
        System.out.println(emp);
        // Create a map of department -> list of Employee names.
        Map<String, List<String>> depEmpMap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName,Collectors.toList())));
        System.out.println("department -> list of Employee names " + depEmpMap);

        // Find the average age of Employees in each department.
        Map<String, Double> depByAgeMap =employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingInt(Employee::getAge)));
        System.out.println("average age of Employees in each department :" + depByAgeMap);

       // Partition Employees into male and female groups, then list their names.
      Map<Boolean, List<String>>  maleFemale = employees.stream().collect(Collectors.partitioningBy(s->"Male".equalsIgnoreCase(s.getGender()),Collectors.mapping(Employee::getName,Collectors.toList())));
        System.out.println(maleFemale);
        //Group employees by department, then within each department find the oldest employee
        Map<String, Optional<Employee>> depOldestEmp = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparingInt(Employee::getAge))));
        System.out.println("Group employees by department, then within each department find the oldest employee : "+ depOldestEmp);

        // Build a map of gender with average age of employees sorted by average age descending
      //  employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)))
       //         .entrySet().stream().sorted();
        // For each department, find the youngest employee, but instead of returning the employee object,
        //return only their name in uppercase.

       Map<String, String> employeeYoung = employees.stream()
                            .collect(Collectors.groupingBy(Employee::getDepartment,
                                    Collectors.collectingAndThen(
                                            Collectors.minBy(Comparator.comparingInt(Employee::getAge)),
                                            opt -> opt.map(e->e.getName().toUpperCase()).orElse("A")

                                    )));
        System.out.println(employeeYoung);

        ///
        Map<Character, Set<String>> namesByFirstLetter = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getName().charAt(0),          // Key: మొదటి అక్షరం (Character)
                        Collectors.mapping(
                                Employee::getName,        // Value గా మార్చడానికి: ఎంప్లాయ్ పేరు
                                Collectors.toSet()           // Set గా భద్రపరచడానికి
                        )
                ));

        System.out.println(namesByFirstLetter);

        //
    }
}