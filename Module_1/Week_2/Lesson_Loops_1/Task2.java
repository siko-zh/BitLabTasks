package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        int i = 0;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while (i < 10) {
            System.out.print(num + " ");
            i++;
        }
    }
}
