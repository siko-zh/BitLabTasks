package Module_2.Week_4.Interface.Task8;

public class Application implements EmployeeInterface {
    Employee[] employees = new Employee[1000];
    int count = 0;

    @Override
    public Employee search(String fullName) {
        Employee empl = new Employee();
        for (int i = 0; i < count; i++) {
            if(fullName.equals(employees[i].getFullName()) && employees[i].getFullName() != null) {
                empl = employees[i];
            }
        }
        return empl;
    }

    @Override
    public Employee oldestEmployee() {
        Employee oldEmpl = new Employee();
        oldEmpl.setAge(Integer.MIN_VALUE);
        for (int i = 0; i < count; i++) {
            if(oldEmpl.getAge() < employees[i].getAge() && employees[i].getFullName() != null) {
                oldEmpl = employees[i];
            }
        }
        return oldEmpl;
    }

    @Override
    public Employee smallestEmployee() {
        Employee smallEmpl = new Employee();
        smallEmpl.setAge(Integer.MAX_VALUE);
        for (int i = 0; i < count; i++) {
            if(smallEmpl.getAge() > employees[i].getAge() && employees[i].getFullName() != null) {
                smallEmpl = employees[i];
            }
        }
        return smallEmpl;
    }

    @Override
    public void addEmployee(Employee e) {
        employees[count] = e;
        count++;
    }

    @Override
    public void deleteEmployee(int index) {
        employees[index] = null;
    }

    @Override
    public void printEmployee() {
        for (int i = 0; i < count; i++) {
            if (employees[i] == null) {
                continue;
            }
            System.out.println(employees[i].toString());
        }
    }
}
