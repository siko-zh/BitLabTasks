package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<Integer> sets = new HashSet<>();
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            sets.add(in.nextInt());
        }

        for (Integer e : sets) {
            sum += e;
        }
        System.out.println(sum);
    }
}
