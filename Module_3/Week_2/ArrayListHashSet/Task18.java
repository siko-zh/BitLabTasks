package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Task18 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        HashSet<String> set = new HashSet<>();
        HashSet<String> set1 = new HashSet<>();

        while (true) {
            String str = in.nextLine();
            if(str.equals("exit")) {
                break;
            } else {
                set.add(str);
            }
        }

        while (true) {
            String str = in.nextLine();
            if(str.equals("exit")) {
                break;
            } else {
                set1.add(str);
            }
        }
        set.addAll(set1);
        System.out.println(set);
    }
}
