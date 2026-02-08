package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " " + i * i);
            System.out.println();
        }
    }
}
