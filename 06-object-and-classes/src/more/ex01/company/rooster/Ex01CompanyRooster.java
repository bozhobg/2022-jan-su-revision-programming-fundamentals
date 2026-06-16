package more.ex01.company.rooster;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;

class Ex01CompanyRooster {

    void main() {
        int count = Integer.parseInt(IO.readln());
        List<Department> deps = new ArrayList<>();

        for (int i = 0; i < count; i++) {
//            name salary position department email age
            String[] split = IO.readln().split("\\s+");
            String department = split[3];

            Department dep = deps.stream()
                    .filter(d -> department.equals(d.getName()))
                    .findFirst()
                    .orElseGet(() -> {
                        Department newDep = new Department(department);
                        deps.add(newDep);

                        return newDep;
                    });

            dep.addEmployee(new Employee(split));
        }

        Department maxDepartment = deps.stream()
                .max(Comparator.comparing(Department::getAverageSalary))
                .get();

        IO.println("Highest Average Salary: %s".formatted(maxDepartment.getName()));
        maxDepartment.getEmployees() .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .forEach(IO::println);
    }
}
