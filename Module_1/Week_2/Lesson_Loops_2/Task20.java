package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (true) {
            int n = sc.nextInt();
            if(n == 0) {
                System.out.println(count);
                break;
            }
            count++;
        }
    }
}
