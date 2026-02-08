package Module_3.Week_4.StreamAPI.Task14;

import java.util.Comparator;
import java.util.List;

public class EmployeeStream {
    static void printUniqueLastNames(List<Employee> employees) {
        employees.stream()
                .sorted((Employee s1, Employee s2) -> (int) s1.getSalary() - (int) s2.getSalary())
                .forEach(employee -> System.out.println(employee.toString()));
    }

    static double calculateAverageSalaryOfEmployeesYoungerThan30( List<Employee> employees){
        return employees.stream()
                .filter(employee -> employee.getAge() < 30)
                .mapToDouble(Employee::getSalary).average().orElseThrow();
    }

    static double findMaximumSalaryOfEmployeesOlderThan50( List<Employee> employees) {
        return employees.stream()
                .filter(employee -> employee.getAge() > 50)
                .mapToDouble(Employee::getSalary).max().orElseThrow();
    }
}
