package Module_3.Week_3.Generics.Task6;

import java.lang.reflect.Array;
import java.util.*;

public class StudentList <T extends Student>{
    private List<T> students = new ArrayList<>();

    public StudentList() {
    }

    public StudentList(List<T> students) {
        this.students = students;
    }

    void addStudent(T student){
        students.add(student);
    }

    void removeStudent(T student){
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).equals(student)) {
                students.remove(i);
            }
        }
    }

    T getHighestGpaStudent() {
        T StudentWithHighGPA = null;
        Double MaxGPA = 0.0;
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getGpa() > MaxGPA) {
                MaxGPA = students.get(i).getGpa();
                StudentWithHighGPA = students.get(i);
            }
        }
        return StudentWithHighGPA;
    }

    void sortByLastName() {
        students.sort(Comparator.comparing(Student::getLastName));
    }

    List<T> getStudents(){
        return students;
    }

    void swap(int index1, int index2) {
        T temp = students.get(index1);

        students.set(index1, students.get(index2));
        students.set(index2, temp);
    }
}
