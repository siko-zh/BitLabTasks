package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task9 {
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

        for (int i = 0; i < list.size(); i++) {
            if(list.get(i) == 1) {
                list.remove(i);
            }
            for (int j = 1; j < list.size(); j++) {
                if(list.get(j) % list.get(i) == 0 && j != i) {
                    list.remove(j);
                }
            }
        }

        for (Integer e : list) {
            System.out.print(e + " ");
        }
    }
}
