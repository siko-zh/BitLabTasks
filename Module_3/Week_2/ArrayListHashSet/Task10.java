package Module_3.Week_2.ArrayListHashSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();



        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt());
        }

        int list1Size = in.nextInt();

        for (int i = 0; i < list1Size; i++) {
            list1.add(in.nextInt());
        }

        Collections.sort(list);

        System.out.println("Sorted first array:");

        for(Integer e : list) {
            System.out.print(e + " ");
        }

        Collections.sort(list1);

        System.out.println("\nSorted second array:");

        for(Integer e : list1) {
            System.out.print(e + " ");
        }

        list.addAll(list1);

        Collections.sort(list);
        System.out.println("\nSorted third array:");

        for(Integer e : list) {
            System.out.print(e + " ");
        }
    }
}
