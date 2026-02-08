package Module_1.Week_4;

import java.util.Scanner;

public class Task26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String[] textCopy = text.split(" ");
        String result = "";

        for (int i = 0; i < textCopy.length; i++) {
            if(textCopy[i].equals("<")) {
                result += textCopy[i + 1] + " ";
            }
        }
        System.out.println(result);


    }
}