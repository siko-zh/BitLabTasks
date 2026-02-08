package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if(b == 7 && (c == 7 || c == 0) && (d == 1 || d == 5 || d == 7)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}