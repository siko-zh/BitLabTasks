package Module_3.Week_2.MapHashMap;


import java.util.HashMap;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashMap<String, Integer> Bombardirs = new HashMap<>();

        for (int i = 0; i < 5; i++) {
            Bombardirs.put(in.next(), in.nextInt());
        }

        System.out.println(Bombardirs.size());
    }
}
