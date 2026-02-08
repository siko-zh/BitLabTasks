package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        double sum = 0.0;
        ArrayList<Integer> list = new ArrayList<>();
        
        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }

        for(Integer e : list) {
            sum += e;
        }
        System.out.println(sum / listSize);
    }
}
