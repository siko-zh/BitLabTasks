package Module_3.Week_2.MapHashMap.Task7;

import java.util.HashMap;
import java.util.Map;

public class StudentGrades {
    private Map<String, Integer> grades = new HashMap<>();
    void addStudent(String name, int grade){
        grades.put(name, grade);
    }
    void printStudentsAboveGrade(int threshold){
        for (String key : grades.keySet()) {
            if(grades.get(key) > threshold) {
                System.out.println(key + ": " + grades.get(key));
            }
        }
    }
}
