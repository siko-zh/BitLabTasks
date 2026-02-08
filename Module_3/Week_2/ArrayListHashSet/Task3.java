package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();


        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }
        int prevMax = Integer.MIN_VALUE;
        int max = list.get(0);

        for (Integer e : list) {
            if(e > max) {
                prevMax = max;
                max = e;
            } else if(e > prevMax) {
                prevMax = e;
            }
        }
        System.out.println(prevMax);
    }
}
