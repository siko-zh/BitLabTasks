package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int thirdN = n % 100 % 10;
        int secondN = n % 100 / 10;

        System.out.println(thirdN);
        System.out.println(secondN);
    }
}
