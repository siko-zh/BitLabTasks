package Module_1.Week_4;

import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        String text1 = sc.nextLine();

        if(text.contains(text1)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
