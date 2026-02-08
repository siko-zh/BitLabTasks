package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        int square = number * number;
        int cube = number * number * number;

        System.out.println(square);
        System.out.println(cube);
    }
}
