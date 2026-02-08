package Module_2.Week_2.Incapsulation.Task9;

public class StudentHouse {
    String name;
    Student[] students= new Student[1000];
    int size = 0;

    public StudentHouse(String name) {
        this.name = name;
    }

    public StudentHouse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void printStudents() {
        for (int i = 0; i < size; i++) {
            if(students[i] == null) {
                continue;
            }
            System.out.println(students[i].toString());

        }
    }
    void deleteStudent(int i) {
        students[i] = null;
    }

    void addStudent(Student student) {
        students[size] = student;
        size++;
    }

    Student theBestStudent() {
        double maxGPA = Integer.MIN_VALUE;
        int indexOfStudent = 0;
        for (int i = 0; i < size; i++) {
            if(students[i].gpa > maxGPA) {
                maxGPA = students[i].gpa;
                indexOfStudent = i;
            }
        }
        return students[indexOfStudent];
    }
}
