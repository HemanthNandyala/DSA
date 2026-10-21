package StreamScenario;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

// --- 1. POJO Model Class ---
class Employeee {
    private String name;
    private String department;
    private int age;
    private String gender;
    private double salary;

    public Employeee() {
    }

    public Employeee(String name, String department, int age, String gender, double salary) {
        this.name = name;
        this.department = department;
        this.age = age;
        this.gender = gender;
        this.salary = salary;
    }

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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employeee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                '}';
    }

}

// --- 2. Main Utility Class ---
public class EmployeeStreamUtility {

    public static void main(String[] args) {
        // Dataset with added salaries and business departments (HR, Finance, IT, Marketing, Operations)
        List<Employeee> employees = Arrays.asList(
                new Employeee("SRK", "Finance", 31, "Male", 95000.0),
                new Employeee("Salman", "Operations", 44, "Male", 88000.0),
                new Employeee("Katrina", "HR", 21, "Female", 52000.0),
                new Employeee("Kareena", "Marketing", 34, "Female", 74000.0),
                new Employeee("Hrithik", "Finance", 30, "Male", 112000.0),
                new Employeee("Aish", "HR", 25, "Female", 63000.0),
                new Employeee("Deepika", "IT", 28, "Female", 105000.0),
                new Employeee("Ranbir", "Marketing", 32, "Male", 78000.0),
                new Employeee("Anushka", "Operations", 33, "Female", 89000.0),
                new Employeee("Akshay", "IT", 48, "Male", 130000.0)
        );

        // Problem: Get employee with max salary and reverse their name
        Optional<String> named = employees.stream().max(Comparator.comparingDouble(e-> e.getSalary())).
                map(Employeee::getName).map(name -> new StringBuilder(name).reverse().toString());
        System.out.println(named);







       /* Optional<String> reversedNameOfHighestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary)) // 1. Max salary unna Employee ని కనుక్కోవడం
                .map(Employee::getName)                               // 2. Name ని Extract చేయడం
                .map(name -> new StringBuilder(name).reverse().toString()); // 3. Name ని Reverse చేయడం

        reversedNameOfHighestPaid.ifPresent(name ->
                System.out.println("Reversed Name of Highest Paid Employee: " + name)
        ); */
    }
}

