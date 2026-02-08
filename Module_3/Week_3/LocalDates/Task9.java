package Module_3.Week_3.LocalDates;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();

        LocalDateTime flyTime = LocalDateTime.parse(text);
        flyTime = flyTime.plusHours(1);
        flyTime = flyTime.plusMinutes(30);
        System.out.println(flyTime);
    }
}
