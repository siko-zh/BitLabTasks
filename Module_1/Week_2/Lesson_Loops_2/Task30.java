package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int needToPay = 0;
        int result = 0;
        for (int i = 1; i <= w; i++) {
            needToPay += k * i;
        }
        result = needToPay - n;
        System.out.println(result);
    }
}
