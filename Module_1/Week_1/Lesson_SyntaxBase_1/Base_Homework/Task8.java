package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int L = sc.nextInt();

        double R = L / (2 * 3.14);
        double S = 3.14 * R * R;

        System.out.println(R);
        System.out.println(S);
    }
}
