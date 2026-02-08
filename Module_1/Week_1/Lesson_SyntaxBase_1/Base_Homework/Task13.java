package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int firstN = n / 10;
        int secondN = n % 10;

        int result = secondN * 10 + firstN;

        System.out.println(result);
    }
}
