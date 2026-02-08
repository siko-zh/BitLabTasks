package Module_1.Week_4;

import java.util.Scanner;

public class Task28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String[] strings = str1.split(" ");

        for (int i = 0; i < strings.length; i++) {
            String temp = "";
            for (int j = strings[i].length() - 1; j >= 0; j--) {
                temp += strings[i].charAt(j);
            }
            strings[i] = temp;
        }

        for (int i = 0; i < strings.length; i++) {
            System.out.print(strings[i] + " ");
        }
    }
}