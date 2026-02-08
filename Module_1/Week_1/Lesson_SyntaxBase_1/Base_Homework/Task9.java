package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int firstN = a * 2;
        int secondN = b - 3;
        int thirdN = c * c;

        int result = firstN + secondN + thirdN;

        System.out.println(result);

    }
}
