package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if(b == c && c == d) {
            System.out.println(1);
        } else if (a == c && c == d) {
            System.out.println(2);
        } else if (a == b && b == d) {
            System.out.println(3);
        } else {
            System.out.println(4);
        }
    }
}