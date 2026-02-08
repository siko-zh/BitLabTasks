package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<String> sets = new HashSet<>();

        for (int i = 0; i < 10; i++) {
            sets.add(in.nextLine());
        }
        System.out.println(sets.size());
    }
}
