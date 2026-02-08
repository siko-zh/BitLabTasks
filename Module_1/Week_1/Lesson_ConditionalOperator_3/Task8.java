package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int max = Integer.MIN_VALUE;

        if(a > max) {
            max = a;
        }
        if(b > max) {
            max = b;
        }
        if(c > max) {
            max = c;
        }
        if (d > max) {
            max = d;
        }

        if(max % 2 == 0) {
            System.out.println(max);
        } else {
            System.out.println("NO RESULT");
        }


    }
}