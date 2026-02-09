package gokul.year2025.Dec2025.Streams;

import java.util.*;
import java.util.stream.Collectors;

public class Group {
    //Problem: Group employees by department, filter salary > 30k, return top 3 highest-paid per department.
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Engineering", 40000),
                new Employee("Engineering", 50000),
                new Employee("Engineering", 30000),  // <30k, should be filtered
                new Employee("Engineering", 55000),
                new Employee("Engineering", 45000),
                new Employee("HR", 60000),
                new Employee("HR", 35000),
                new Employee("HR", 25000),  // <30k, filtered
                new Employee("Sales", 70000),
                new Employee("Sales", 32000)
        );
        Map<String, List<Employee>> result = getTop3ByDept(employees);

        System.out.println("Top 3 by Department (salary > 30k):");
        result.forEach((dept, list) -> {
            System.out.println(dept + ": " + list);
        });
    }

    public static Map<String, List<Employee>> getTop3ByDept(List<Employee> employees) {
        Map<String, List<Employee>> employeeByDept = new HashMap<>();
        // Use Streams: groupingBy + sorting + limit 3 per group

        Map<String, List<Employee>> collect = employees.stream()
                .filter(employee -> employee.salary > 30000)
                .collect(Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                                        .limit(3)
                                        .collect(Collectors.toList())
                        )
                ));

        return collect;
    }

    static class Employee {
        String dept;
        int salary;

        Employee(String d, int s) {
            dept = d;
            salary = s;
        }

        public String getDept() {
            return dept;
        }

        public void setDept(String dept) {
            this.dept = dept;
        }

        public void setSalary(int salary) {
            this.salary = salary;
        }

        public int getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "dept='" + dept + '\'' +
                    ", salary=" + salary +
                    '}';
        }
    }


}
