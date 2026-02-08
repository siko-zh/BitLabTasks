package Module_3.Week_2.MapHashMap;


import java.util.HashMap;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        HashMap<Character, Integer> hashMap = new HashMap<>();

        char[] array = str.toCharArray();

        for (int i = 0; i < array.length; i++) {
            int count = 0;
            for (int j = 0; j < array.length; j++) {
                if(array[i] == array[j]) {
                    count++;
                }
            }
            hashMap.put(array[i], count);
        }
        for (Character key : hashMap.keySet()) {
            System.out.println("'" + key + "'" + " occurs " + hashMap.get(key) + " times");
        }
    }
}
