package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();

        LocalDateTime deadLine = LocalDateTime.of(2024, 10, 23, 18, 50);
        LocalDateTime passedTime = LocalDateTime.parse(text);

        if(passedTime.isAfter(deadLine)) {
            System.out.println("Fail");
        } else {
            System.out.println("Success");
        }
    }
}
