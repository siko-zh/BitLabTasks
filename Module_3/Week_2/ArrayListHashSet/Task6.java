package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        int l = in.nextInt();
        int r = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();


        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }

        for (int i = 0; i < listSize; i++) {
            if(l <= i && i <= r) {
                list1.add(list.get(i));
            }
        }
        Collections.reverse(list1);
        for(Integer e : list1) {
            System.out.print(e + " ");
        }
    }
}
