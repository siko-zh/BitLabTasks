package Module_3.Week_4.StreamAPI;
import java.util.ArrayList;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> arrayList = new ArrayList<>();
        int size = in.nextInt();
        for (int i = 0; i < size; i++) {
            arrayList.add(in.nextInt());
        }

        System.out.println(arrayList.stream().reduce(Integer.MIN_VALUE, Integer::max));
    }
}
