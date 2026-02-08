package Module_1.Week_1.Lesson_ConditionalOperator_3;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        if(size <= 171) {
            System.out.println("S");
        } else if(size <= 177) {
            System.out.println("M");
        } else if(size <= 183) {
            System.out.println("L");
        } else if(size <= 189) {
            System.out.println("XL");
        }
    }
}
