package Module_3.Week_1.StringBufferStringBuilder;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.nextLine());
        StringBuilder sb1 = new StringBuilder(sc.nextLine());
        int index = sc.nextInt();
        System.out.println(sb.insert(index, sb1));

    }
}