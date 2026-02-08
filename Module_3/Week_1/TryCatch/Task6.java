package Module_3.Week_1.TryCatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            try {
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("Sum of numbers: " + (a + b));
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid data entered. Try again");
                sc.next();
            }
        }
    }
}
