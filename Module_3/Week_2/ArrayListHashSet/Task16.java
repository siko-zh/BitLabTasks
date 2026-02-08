package Module_3.Week_2.ArrayListHashSet;

import java.util.HashSet;
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<String> sets = new HashSet<>();
        int sum = 0;

        while (true) {
            String str = in.nextLine();
            if(str.equals("stop")) {
                break;
            } else {
                sets.add(str.toLowerCase());
            }
        }

        for(String e : sets) {
            for (int i = 0; i < e.length(); i++) {
                if(e.charAt(i) == 'a' || e.charAt(i) == 'e' || e.charAt(i) == 'i' || e.charAt(i) == 'o' || e.charAt(i) == 'u') {
                    sum++;
                }
            }
        }

        System.out.println(sum);
    }
}
