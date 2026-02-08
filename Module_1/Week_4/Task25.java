package Module_1.Week_4;

import java.util.Scanner;

public class Task25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int count = 0;
        text = text.substring(text.indexOf("<") + 1, text.indexOf(">"));
        System.out.println(text.trim());
    }
}