package Module_1.Week_3.Lesson_Arrray_2;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = {{12,5,7,6},{4,0,2,7},{9,1,3,2},{10,-2,4,6}};
        int n = sc.nextInt();
        int m = sc.nextInt();

        System.out.println(matrix[n][m]);
    }
}
