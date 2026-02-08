package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int result = 0;
        while (true) {
            int n = sc.nextInt();
            if(Math.abs(n) % 2 == 1) {
                result += n;
            }
            if(n == 0) {
                System.out.println(result);
                break;
            }
        }
    }
}
