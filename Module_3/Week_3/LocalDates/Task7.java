package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();

        LocalDateTime localDateTime =LocalDateTime.parse(text);
        System.out.println("The event took place on " + localDateTime.getMonth() + " " + localDateTime.getDayOfMonth() + ", " + localDateTime.getYear() + " at " + localDateTime.getHour()+ ":" + localDateTime.getMinute() + ":" + localDateTime.getSecond() + ".");
    }
}
