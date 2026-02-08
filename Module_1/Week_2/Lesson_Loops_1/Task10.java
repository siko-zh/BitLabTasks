package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        for (int i = n; i <= m; i++) {
            if(i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
