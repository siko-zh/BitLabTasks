package Module_3.Week_4.StreamAPI;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.*;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> arrayList = new ArrayList<>();
        int size = in.nextInt();
        for (int i = 0; i < size; i++) {
            arrayList.add(in.nextInt());
        }

        arrayList.stream().filter(s -> s % 2 == 0).forEach(s -> System.out.print(s + " "));
    }
}
