package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String localDateString = in.nextLine();
        LocalDate localDate = LocalDate.parse(localDateString);

        System.out.println(localDate.getDayOfMonth() + " " + localDate.getMonth() + " " + localDate.getYear());
    }
}
