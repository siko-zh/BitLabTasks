package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if(year % 4 == 0 || (year % 100 == 0 && year % 400 != 0)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }
}
