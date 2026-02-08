package Module_1.Week_1.Lesson_SyntaxBase_1.Base_Homework;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        String surname = sc.nextLine();
        int age = sc.nextInt();
        sc.nextLine();
        String country = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname);
        System.out.println("Age: " + age);
        System.out.println("Country: " + country);
    }
}
