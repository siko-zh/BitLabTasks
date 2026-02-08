package Module_1.Week_4;

import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if(Character.isDigit(text.charAt(i))) {
                count += Integer.parseInt(String.valueOf(text.charAt(i)));
            }
        }
        System.out.println(count);
    }
}