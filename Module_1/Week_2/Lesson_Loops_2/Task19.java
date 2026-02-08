package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        float result = 0;
        int count = 0;
        for (int i = n; i <= m; i++) {
            result += i;
            count++;
        }

        System.out.println(result / count);
    }
}
