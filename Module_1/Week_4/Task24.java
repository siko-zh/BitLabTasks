package Module_1.Week_4;

import java.util.Scanner;

public class Task24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int count = 0;
        String[] texts = text.split(" ");

        for (int i = 0; i < texts.length; i++) {
            texts[i] = Character.toUpperCase(texts[i].charAt(0)) + texts[i].substring(1);

            System.out.print(texts[i] + " ");
        }
    }
}