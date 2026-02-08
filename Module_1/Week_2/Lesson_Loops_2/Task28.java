package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        for (int i = a; i <= b; i++) {
            if(i % d == c) {
                System.out.print(i + " ");
            }
        }

    }
}
