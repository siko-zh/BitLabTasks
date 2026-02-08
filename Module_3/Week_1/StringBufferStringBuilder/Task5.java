package Module_3.Week_1.StringBufferStringBuilder;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer(sc.nextLine());
        int start = sc.nextInt();
        int end = sc.nextInt();
        sc.nextLine();
        StringBuffer word = new StringBuffer(sc.nextLine());

        sb.replace(start, end, String.valueOf(word));
        System.out.println(sb);
    }
}