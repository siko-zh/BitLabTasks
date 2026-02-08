package Module_1.Week_4;

import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        for (int i = 0; i < text.length(); i++) {
            if(text.charAt(i) == 'a') {
                System.out.print('o');
            } else {
                System.out.print(text.charAt(i));
            }
        }
    }
}
