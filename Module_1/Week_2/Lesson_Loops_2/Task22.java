package Module_1.Week_2.Lesson_Loops_2;

import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0;
        int count = 0;
        while (true) {
            int n = sc.nextInt();
            sum += n;
            if(n == 0) {
                break;
            }
            count++;
        }
        System.out.println(sum / count);
    }
}
