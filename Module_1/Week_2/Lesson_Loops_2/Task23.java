package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = Integer.MIN_VALUE;
        int n = sc.nextInt();
        int count = 0;
        while (n != 0) {
            n = sc.nextInt();
            if(n > max) {
                max = n;
            }
        }
        System.out.println(max);
    }
}
