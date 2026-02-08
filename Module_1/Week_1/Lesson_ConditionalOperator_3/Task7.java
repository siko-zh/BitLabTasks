package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = Integer.MIN_VALUE;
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

        System.out.println(max - min);


    }
}

