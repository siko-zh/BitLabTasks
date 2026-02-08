package Module_1.Week_2.Lesson_Loops_1;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }
}
