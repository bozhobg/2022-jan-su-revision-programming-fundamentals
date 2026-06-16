package more.ex01.company.rooster;

import java.util.ArrayList;
import java.util.List;

class Department {
    private String name;
    private List<Employee> employees;

    Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    String getName() {
        return this.name;
    }

    List<Employee> getEmployees() {
        return this.employees;
    }

    void addEmployee(Employee emp) {
        this.employees.add(emp);
    }

    double getAverageSalary() {
        return this.employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }
}