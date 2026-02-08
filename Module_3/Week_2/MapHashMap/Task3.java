package Module_3.Week_2.MapHashMap;


import java.util.HashMap;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashMap<String, Integer> Bombardirs = new HashMap<>();

        while(true) {
            if(Bombardirs.size() == 5) {
                break;
            } else {
                Bombardirs.put(in.next(), in.nextInt());
            }
        }
        for (String key : Bombardirs.keySet()) {
            System.out.println(key + " scored " + Bombardirs.get(key) + " goals in EPL");
        }
    }
}
