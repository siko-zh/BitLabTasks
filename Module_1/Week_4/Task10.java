package Module_1.Week_4;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        char[] symbols = text.toCharArray();
        char[] copyOfText = new char[text.length() * 2];
        int k = 0;
        for (int i = 0; i < text.length(); i++) {
            copyOfText[k] = symbols[i];
            copyOfText[k + 1] = symbols[i];
            k++;
            k++;
        }

        for (int i = 0; i < copyOfText.length; i++) {
            System.out.print(copyOfText[i]);
        }
    }
}
