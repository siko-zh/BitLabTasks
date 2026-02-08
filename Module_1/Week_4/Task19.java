package Module_1.Week_4;

import java.util.Scanner;

public class Task19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int num = Integer.parseInt(String.valueOf(text.charAt(0))) * 2;
        char letter = text.charAt(1);

        String text1 = "";
        text1 += String.valueOf(letter) + num;
        System.out.println(text1);

    }
}