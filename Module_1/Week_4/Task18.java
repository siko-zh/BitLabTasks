package Module_1.Week_4;

import java.util.Scanner;

public class Task18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();

        String str1Copy = "";
        int count = 0;

        for (int i = str1.length() - 1; i >= 0; i--) {
            str1Copy += str1.charAt(i);
        }

        if(str1.equals(str1Copy)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}