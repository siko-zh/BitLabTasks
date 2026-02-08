package Module_3.Week_2.ArrayListHashSet.Task20;

import java.util.Set;

public class Student {
    private String name;
    private Set<String> courses;

    public Student(String name, Set<String> courses) {
        this.name = name;
        this.courses = courses;
    }

    public Student(String name) {
        this.name = name;
    }

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void addCourse(String course) {
        courses.add(course);
    }
    void removeCourse(String course) {
        courses.remove(course);
    }
    void listCourses() {
        for(String e : courses) {
            System.out.println(e);
        }
    }
}
