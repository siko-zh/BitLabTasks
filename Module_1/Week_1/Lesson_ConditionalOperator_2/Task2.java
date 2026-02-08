package Module_1.Week_1.Lesson_ConditionalOperator_2;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if(n % 17 == 0) {
            System.out.println("DIVISIBLE BY 17");
        }
    }
}
