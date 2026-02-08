package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int num = in.nextInt();
            if(num != 0) {
                list.add(num);
            } else {
                break;
            }
        }
        HashSet<Integer> set = new HashSet<>();

        set.addAll(list);

        list.removeAll(list);

        list.addAll(set);

        System.out.println(list);
    }
}
