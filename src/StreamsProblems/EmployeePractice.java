package StreamsProblems;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeePractice {

    public static void main(String[] args)
    {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Hemanth", "IT", 85000),
                new Employee(2, "Satya", "IT", 95000),
                new Employee(3, "Rahul", "IT", 60000),
                new Employee(4, "Priya", "HR", 70000),
                new Employee(5, "Ananya", "HR", 75000),
                new Employee(6, "Vikram", "Finance", 110000),
                new Employee(7, "Suresh", "Finance", 90000)
        );

        //Get second highest salary Employee
        Map<String,Optional<Employee>> highestPaidEmployee =getHighestSalary(employees);
        System.out.println(highestPaidEmployee);

        Optional<Employee> secondHighestSalary = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).skip(1).findFirst();

        System.out.println("Second Highest salary Employee ::" + secondHighestSalary);

        //Department-wise Average Salary & Count (Summarizing)





    }
    //Get Highest Salary employee
    public static Map<String, Optional<Employee>> getHighestSalary(List<Employee> list)
    {
       return  list.stream().
               collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
    }








}

class Employee{
    private int id;
    private String name;
    private String department;
    private double salary;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee(int id, String name, String department, double salary)
    {
        this.id = id;
        this.name = name;
        this.department=department;
        this.salary=salary;
    }
    public int getId() { return id;}
    public String getName(){return name;}
    public String getDepartment(){return department;}
    public double getSalary(){return salary;}

    @Override
    public String toString()
    {
        return name;
    }
}