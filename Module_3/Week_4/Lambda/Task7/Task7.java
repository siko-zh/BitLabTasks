package Module_3.Week_4.Lambda.Task7;

import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> arrayList = new ArrayList<>();
        while (true) {
            String text = in.next();
            if(text.equals("exit")) {
                break;
            } else{
                arrayList.add(text);
            }
        }



        Sort arraySort = (arrayToSort) -> {
            for (int i = 0; i < arrayToSort.size(); i++) {
                for (int j = 0; j < arrayToSort.size() - i - 1; j++) {
                    if(arrayToSort.get(j).length() > arrayToSort.get(j + 1).length()) {
                        String temp = arrayToSort.get(j);
                        arrayToSort.set(j, arrayToSort.get(j + 1));
                        arrayToSort.set(j + 1, temp);
                    }
                }
            }
            return arrayToSort;
        };

        arraySort.sort(arrayList);

        System.out.println(arrayList);


    }
}
