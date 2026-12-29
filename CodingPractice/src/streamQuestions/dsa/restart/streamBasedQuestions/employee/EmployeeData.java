package streamQuestions.dsa.restart.streamBasedQuestions.employee;

import java.util.List;

public record EmployeeData(int id, String name, String department, int age, double salary) {
    public static List<EmployeeData> empls = List.of(
            new EmployeeData(1, "Alice", "IT", 30, 90000),
            new EmployeeData(2, "Bob", "IT", 25, 75000),
            new EmployeeData(3, "Charlie", "HR", 35, 65000),
            new EmployeeData(4, "Diana", "HR", 28, 75000),
            new EmployeeData(5, "Eve", "Finance", 40, 110000),
            new EmployeeData(6, "Frank", "Finance", 32, 95000) );
}
