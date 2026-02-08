package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = 0;
        int k = 3;
        for (int i = 1; i <= n; i++) {
            result += k;
            k += 3;
        }
        System.out.println(result);
    }
}
