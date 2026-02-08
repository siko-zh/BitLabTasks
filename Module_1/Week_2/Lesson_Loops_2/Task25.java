package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double result = 0;
        while (true) {
            double n = sc.nextDouble();
            if(n == 0) {
                System.out.println(result);
                break;
            }
            result *= n;
        }
    }
}
