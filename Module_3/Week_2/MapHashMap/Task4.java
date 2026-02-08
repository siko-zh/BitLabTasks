package Module_3.Week_2.MapHashMap;


import java.util.HashMap;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        HashMap<String, Integer> hashMap = new HashMap<>();

        String[] array = str.split(" ");

        for (int i = 0; i < array.length; i++) {
            int count = 0;
            for (int j = 0; j < array.length; j++) {
                if(array[i].equals(array[j])) {
                    count++;
                }
            }
            hashMap.put(array[i], count);
        }
        for (String key : hashMap.keySet()) {
            System.out.println("'" + key + "'" + " occurs " + hashMap.get(key) + " times");
        }
    }
}
