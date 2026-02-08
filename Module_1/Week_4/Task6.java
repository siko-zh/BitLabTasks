package Module_1.Week_4;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        String letter = sc.nextLine();

        int indexOfLetter = text.indexOf(letter);

        if(indexOfLetter == -1) {
            System.out.println("THERE IS NO SUCH LETTER");
        } else {
            System.out.println(indexOfLetter);
        }
    }
}
