package Module_2.Week_2.ClassesAndObjects.Task6;

public class Student {
    int id;
    String name;
    String surname;
    double gpa;

    public Student(int id, String name, String surname, double gpa) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.gpa = gpa;
    }

    public Student() {
    }
    String getStudentData() {
        return "ID:" + id + "Full Name:" + name + " " + surname + "GPA:" + gpa;
    }
}
