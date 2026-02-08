package Module_1.Week_4;

import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] array = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

        String number = sc.nextLine();

        for (int i = 0; i < array.length; i++) {
            if(number.equals(array[i])) {
                System.out.println(array[i]);
            }
        }
    }
}
