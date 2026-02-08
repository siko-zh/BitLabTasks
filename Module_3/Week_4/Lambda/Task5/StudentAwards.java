package Module_3.Week_4.Lambda.Task5;

import java.util.ArrayList;

public class StudentAwards {
    Student theMostGPA(ArrayList<Student> students){
        BestStudent theMostGPA = (students1) -> {
            Student studentWithMostGPA = students1.get(0);
            double maxGPA = students1.get(0).getGpa();
            for (Student student : students1) {
                if(student.getGpa() > maxGPA) {
                    maxGPA = student.getGpa();
                    studentWithMostGPA = student;
                }
            }
            return studentWithMostGPA;
        };
        return theMostGPA.theBest(students);
    }

    Student theMostAge(ArrayList<Student> students) {
        BestStudent theMostAge = (students1) -> {
            Student oldestStudent = students1.get(0);
            int maxGPA = students1.get(0).getAge();
            for (Student student : students1) {
                if(student.getAge() > maxGPA) {
                    maxGPA = student.getAge();
                    oldestStudent = student;
                }
            }
            return oldestStudent;
        };
        return theMostAge.theBest(students);
    }

    Student theLongestFullName(ArrayList<Student> students) {
        BestStudent theLongestFullName = (students1) -> {
          Student longestFullNameStudent = students1.get(0);
          int maxFullNameLength = students1.get(0).getFullName().length();
          for (Student student : students1) {
              if(student.getFullName().length() > maxFullNameLength) {
                  maxFullNameLength = student.getFullName().length();
                  longestFullNameStudent = student;
              }
          }
          return longestFullNameStudent;
        };
        return theLongestFullName.theBest(students);
    }

    Student theHighest(ArrayList<Student> students) {
        BestStudent theHighest = (students1) -> {
            Student higherStudent = students1.get(0);
            int maxHeight = students1.get(0).getHeight();
            for (Student student : students1) {
                if(student.getHeight() > maxHeight) {
                    maxHeight = student.getHeight();
                    higherStudent = student;
                }
            }
            return higherStudent;
        };
        return theHighest.theBest(students);
    }
}
