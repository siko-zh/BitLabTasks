package Module_3.Week_1.StringBufferStringBuilder;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer(sc.nextLine());
        char char1 = sc.next().charAt(0);
        char char2 = sc.next().charAt(0);

        for (int i = 0; i < sb.length(); i++) {
            if(sb.charAt(i) == char1) {
                sb.setCharAt(i, char2);
            }
        }
        System.out.println(sb);
    }
}