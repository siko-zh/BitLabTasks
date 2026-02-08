package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<String> sets = new HashSet<>();
        int lengthSum = 0;

        while (true) {
            String str = in.nextLine();
            if(str.equals("stop")) {
                break;
            } else {
                sets.add(str);
            }
        }

        for(String e : sets) {
            lengthSum += e.length();
        }

        System.out.println(lengthSum);
    }
}
