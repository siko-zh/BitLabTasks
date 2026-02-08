package Module_1.Week_1.Lesson_ConditionalOperator_2;

import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if((a - b) / 100 != 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
