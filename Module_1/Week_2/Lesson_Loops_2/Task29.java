package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 0;
        for (int i = 0; i <= n; i++) {
            result += i * i;
        }
        System.out.println(result);
    }
}
