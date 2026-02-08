package Module_1.Week_4;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        if ("java".equalsIgnoreCase(text)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }
}
