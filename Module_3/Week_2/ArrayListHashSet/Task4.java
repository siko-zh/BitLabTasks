package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();


        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }
        int count = 0;


        for (Integer e : list) {
            if(e > 0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
