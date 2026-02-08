package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> seen = new ArrayList<>();
        ArrayList<Integer> duplicates = new ArrayList<>();

        while (true) {
            int num = in.nextInt();
            if(num != 0) {
                list.add(num);
            } else {
                break;
            }
        }

        for (Integer e : list) {
            if(seen.contains(e)) {
                duplicates.add(e);
            } else {
                seen.add(e);
            }
        }

        System.out.println(duplicates);
    }
}
