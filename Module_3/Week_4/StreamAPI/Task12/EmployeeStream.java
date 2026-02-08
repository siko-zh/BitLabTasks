package Module_3.Week_4.StreamAPI.Task12;
import java.util.*;
import java.util.stream.*;

public class EmployeeStream {
    static void printUniqueLastNames(List<Employee> employees) {
        employees.stream()
                .sorted((Employee s1, Employee s2) -> (int) s1.getSalary() - (int) s2.getSalary())
                .forEach(employee -> System.out.println(employee.toString()));
    }
}
