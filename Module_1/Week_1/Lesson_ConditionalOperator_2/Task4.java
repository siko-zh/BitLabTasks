package Module_1.Week_1.Lesson_ConditionalOperator_2;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int first = sc.nextInt();
        int second = sc.nextInt();

        if(first - second == 10) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
