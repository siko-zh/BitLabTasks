package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        LocalDate localDate = LocalDate.ofYearDay(in.nextInt(), in.nextInt());
        System.out.println(localDate);
    }
}
