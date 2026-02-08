package Module_1.Week_1.Lesson_ConditionalOperator_2;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int classNum = sc.nextInt();

        if(classNum <= 4) {
            System.out.println("Beginners School");
        } else if(classNum <= 9) {
            System.out.println("Middle School");
        } else if(classNum <= 11) {
            System.out.println("High School");
        }
    }
}
