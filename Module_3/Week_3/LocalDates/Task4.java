package Module_3.Week_3.LocalDates;

import java.time.LocalDate;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        LocalDate firstEmployeeBD = LocalDate.parse(in.nextLine());
        LocalDate secondEmployeeBD = LocalDate.parse(in.nextLine());

        if (firstEmployeeBD.isBefore(secondEmployeeBD)) {
            System.out.println("First employee is elder");
        } else if(secondEmployeeBD.isBefore(firstEmployeeBD)) {
            System.out.println("Second employee is elder");
        } else {
            System.out.println("Birthday in one day");
        }
    }
}
