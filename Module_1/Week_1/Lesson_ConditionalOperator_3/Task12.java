package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = Integer.MIN_VALUE;
        int avg = 0;
        int min = Integer.MAX_VALUE;

        if(a > max) {
            max = a;
        }
        if(b > max) {
            max = b;
        }
        if(c > max) {
            max = c;
        }

        if(a < min) {
            min = a;
        }
        if(b < min) {
            min = b;
        }
        if(c < min) {
            min = c;
        }

        if(a != min && a != max) {
            System.out.println(a);
        } else if (b != min && b != max) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }


    }
}