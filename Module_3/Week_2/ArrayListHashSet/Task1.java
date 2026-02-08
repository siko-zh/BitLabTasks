package Module_3.Week_2.ArrayListHashSet;
import java.util.Scanner;
import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int listSize = in.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < listSize; i++) {
            list.add(in.nextInt() / 2);
        }

        for(Integer e : list) {
            System.out.print(e + " ");
        }
    }
}
