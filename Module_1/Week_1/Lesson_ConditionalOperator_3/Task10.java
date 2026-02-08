package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task10 {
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

        int max1 = max / 10;
        int max2 = max % 10;
        int min1 = min / 10;
        int min2 = min % 10;

        System.out.println(max1 + max2 + min1 + min2);
    }
}