package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task19 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        HashSet<Integer> set = new HashSet<>();

        while (true) {
            int num = in.nextInt();
            if(num == 0) {
                break;
            } else {
                set.add(num);
            }
        }
        int num = in.nextInt();

        if(set.contains(num)) {
            System.out.println("Number " + num + " included in the set.");
        } else {
            System.out.println("Number " + num + " not included in the set.");
        }
    }
}
