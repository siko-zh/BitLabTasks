package Module_3.Week_1.TryCatch;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int result = 0;
        int size = sc.nextInt();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            try {
                array[i] = sc.nextInt();
                result += array[i];
            } catch (InputMismatchException e) {
                array[i] = 0;
                sc.next();
            }
        }
        System.out.println(result);
    }
}
