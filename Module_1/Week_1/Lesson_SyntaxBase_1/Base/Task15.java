package Module_1.Week_1.Lesson_SyntaxBase_1.Base;

import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String companyName = sc.nextLine();
        int profit = sc.nextInt();
        double month = sc.nextDouble();
        double inMonth = profit / month;
        System.out.println("Company " + companyName + " earns " + inMonth + " in a month");
    }
}
