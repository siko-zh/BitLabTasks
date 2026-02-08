package Module_3.Week_1.TryCatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int size = sc.nextInt();
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = sc.nextInt();
            }
            try {
                int index = sc.nextInt();
                System.out.println(array[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error! You should enter a valid index! Element of array cannot be founded!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error! You should enter a number instead of character!");
        }
    }
}
