package Module_2.Week_2.Incapsulation.Task8;

public class main {
    public static void main(String[] args) {
        StudentHouse studentHouse = new StudentHouse("IITU");
        studentHouse.addStudent(new Student(1, "Zhansaya", "Kulbaeva", 4.0));
        studentHouse.addStudent(new Student(2, "Kulash", "Kulashova", 3.8));
        studentHouse.addStudent(new Student(3, "Kamila", "Madi", 3.95));
        studentHouse.addStudent(new Student(4, "Shyryn", "Toktar", 3.96));
        studentHouse.addStudent(new Student(5, "Oliver", "Kim", 3.97));

        System.out.println("NAME - > " + studentHouse.getName());
        studentHouse.deleteStudent(0);
        studentHouse.deleteStudent(1);
        studentHouse.printStudents();
    }
}
