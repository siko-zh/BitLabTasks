package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LocalDate result = LocalDate.MIN;

        while (true) {
            String text = in.nextLine();

            if(text.equals("stop")) {
                break;
            } else {
                LocalDate localDate = LocalDate.parse(text);

                if (localDate.isAfter(result)) {
                    result = localDate;
                }
            }
        }
        System.out.println(result);
    }
}
