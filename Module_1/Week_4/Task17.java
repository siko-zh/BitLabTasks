package Module_1.Week_4;

import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        String str2Copy = "";
        int count = 0;
        if(str1.length() == str2.length()) {
            for (int i = str2.length() - 1; i >= 0; i--) {
                str2Copy += str2.charAt(i);
            }
        }
        if(str1.equals(str2Copy)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}