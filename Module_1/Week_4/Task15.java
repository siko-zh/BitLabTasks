package Module_1.Week_4;

import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if(text.charAt(i) == 'a' || text.charAt(i) == 'A' || text.charAt(i) == 'o' || text.charAt(i) == 'O' || text.charAt(i) == 'i' || text.charAt(i) == 'I' || text.charAt(i) == 'e' || text.charAt(i) == 'E' || text.charAt(i) == 'u' || text.charAt(i) == 'U') {
                count++;
            }
        }
        System.out.println(count);
    }
}