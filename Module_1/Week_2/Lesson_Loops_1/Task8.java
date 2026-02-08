package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 1;
        for (int i = 1; i <= 10; i++) {
            result = n * i;
            System.out.println(n + "*" + i + "=" + result);
        }
    }
}
