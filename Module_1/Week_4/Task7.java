package Module_1.Week_4;

import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        int indexOfLetter = text.indexOf(" ");

        if(indexOfLetter != -1) {
            System.out.println("(" + text.trim() + ")");
        }
    }
}
