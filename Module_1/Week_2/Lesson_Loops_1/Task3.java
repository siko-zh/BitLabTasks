package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        int i = 1;
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while (i <= num) {
            System.out.print(i + " ");
            i++;
        }
    }
}
