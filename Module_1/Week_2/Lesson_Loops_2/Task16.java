package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int count = 0;
        for (int i = n; i <= m; i++) {
            if(i % 2 == 0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
