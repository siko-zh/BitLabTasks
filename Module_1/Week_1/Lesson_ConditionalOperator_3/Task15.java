package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a < b && b < c) {
            System.out.println("YES");
        } else if (a > b && b > c) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}