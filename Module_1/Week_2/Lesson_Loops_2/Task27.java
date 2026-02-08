package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double result = 0;
        for (int i = 1; i <= n; i++) {
            result += (double) 1 /i;
        }
        System.out.println(result);
    }
}
