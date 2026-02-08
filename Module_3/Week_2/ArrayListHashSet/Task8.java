package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> negativeElements = new ArrayList<>();
        int maxElement = Integer.MIN_VALUE;

        while (true) {
            int num = in.nextInt();
            if(num != 0) {
                list.add(num);
            } else {
                break;
            }
        }

        for (Integer e : list) {
            if(e < 0) {
                negativeElements.add(e);
            }
        }

        for (Integer e : negativeElements) {
            System.out.print(e + " ");
            if(e > maxElement) {
                maxElement = e;
            }
        }
        System.out.println();
        System.out.println(maxElement);
    }
}
