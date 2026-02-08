package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        LocalDate fromStart = LocalDate.of(2024, 10, 1);
        int N = in.nextInt();

        System.out.println(fromStart.plusDays(N));
    }
}
