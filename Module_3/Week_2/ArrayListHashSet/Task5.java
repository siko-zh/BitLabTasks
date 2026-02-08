package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        int l = in.nextInt();
        int r = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();


        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }
        int sum = 0;

        for (int i = 0; i < listSize; i++) {
            if(l <= i && i <= r) {
                sum += list.get(i);
            }
        }

        System.out.println(sum);
    }
}
