package Module_1.Week_4;

import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        String letter = sc.nextLine();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if(letter.equalsIgnoreCase(String.valueOf(text.charAt(i)))) {
                count++;
            }
        }
        System.out.println(count);
    }
}
