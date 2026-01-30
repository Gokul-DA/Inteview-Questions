package gokul.Dec2025.Streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    String dept;
    String city;
    int salary;

    Employee(String dept, String city, int salary) {
        this.dept = dept;
        this.city = city;
        this.salary = salary;
    }

    public String getDept() {
        return dept;
    }

    public String getCity() {
        return city;
    }

    public int getSalary() {
        return salary;
    }
}

public class Top2CitiesByDept {

    //You have a list of Employee objects. Each employee has: String dept, String city, int salary.
    //
    //Problem:
    //Write a method using Streams to return the top 2 cities per department where the number of employees is highest (not salary).
    // Return type: Map<String, List<String>> where key is dept and value is a list of up to 2 city names, sorted by descending count.
    public static Map<String, List<String>> top2CitiesByDept(List<Employee> employees) {
//        Map<String, List<String>> result = employees.stream()
//                .collect(Collectors.
//                        groupingBy(Employee::getDept,
//                                Collectors.groupingBy(Employee::getCity, Collectors.collectingAndThen(Collectors.counting(), count -> count.e))
//                        ));


        Map<String, List<String>> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(
                                        Employee::getCity,
                                        Collectors.counting()
                                ),
                                cityCountMap -> cityCountMap.entrySet().stream()
                                        .sorted(Map.Entry.<String,Long>comparingByValue().reversed())
                                        .limit(2)
                                        .map(Map.Entry::getKey)
                                        .collect(Collectors.toList())
                        )));

        return Collections.emptyMap();
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Eng", "Chennai", 50000),
                new Employee("Eng", "Chennai", 60000),
                new Employee("Eng", "Chennai", 55000),
                new Employee("Eng", "Pune", 52000),
                new Employee("Eng", "Pune", 53000),
                new Employee("Eng", "Bangalore", 51000),

                new Employee("HR", "Chennai", 40000),
                new Employee("HR", "Chennai", 42000),
                new Employee("HR", "Pune", 41000),
                new Employee("HR", "Delhi", 43000),
                new Employee("HR", "Delhi", 44000),

                new Employee("Sales", "Mumbai", 60000),
                new Employee("Sales", "Mumbai", 61000),
                new Employee("Sales", "Chennai", 59000)
        );

        Map<String, List<String>> result = top2CitiesByDept(employees);

        System.out.println("Top 2 cities by department (by employee count):");
        result.forEach((dept, cities) ->
                System.out.println(dept + " -> " + cities)
        );
    }
}
