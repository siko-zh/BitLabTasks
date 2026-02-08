package Module_3.Week_4.StreamAPI.Task13;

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
}
