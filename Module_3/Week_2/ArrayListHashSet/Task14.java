package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<Integer> sets = new HashSet<>();

        while (true) {
            int num = in.nextInt();
            if(num != 0) {
                sets.add(num);
            } else {
                break;
            }
        }
        if(sets.contains(77)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
