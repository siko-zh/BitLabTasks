package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sold = sc.nextInt();

        int awardArman = ((sold * 5000) * 5) / 100;

        System.out.println(awardArman);
    }
}
