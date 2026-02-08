package Module_3.Week_1.StringBufferStringBuilder;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());

        System.out.println(sb.reverse());
    }
}
