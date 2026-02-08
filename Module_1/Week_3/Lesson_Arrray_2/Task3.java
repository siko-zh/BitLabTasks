package Module_1.Week_3.Lesson_Arrray_2;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] matrix = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int arrayChoose = sc.nextInt();
        for (int i = 0; i < matrix[arrayChoose].length; i++) {
            System.out.print(matrix[arrayChoose][i] + " ");
        }

    }
}
