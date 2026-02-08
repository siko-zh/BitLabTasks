package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<Integer> sets = new HashSet<>();
        int sum = 0;

        while (true) {
            int num = in.nextInt();
            if(num != 0) {
                sets.add(num);
            } else {
                break;
            }
        }

        for (Integer e : sets) {
            sum += e;
        }
        System.out.println(sum);
    }
}
