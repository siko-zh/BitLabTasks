package Module_1.Week_1.Lesson_ConditionalOperator_2;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if(year <= 2019) {
            System.out.println("NO");
        } else if(year >= 2021) {
            System.out.println("YES");
        } else if(year == 2020) {
            System.out.println("ERROR");
        }
    }
}
