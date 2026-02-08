package Module_1.Week_3.Lesson_Arrray_2;

import java.util.Scanner;

public class Task14 {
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
        int max = matrix[0][0];
        int maxI = 0;
        int maxJ = 0;

        int min = matrix[0][0];
        int minI = 0;
        int minJ = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] > max) {
                    max = matrix[i][j];
                    maxI = i;
                    maxJ = j;

                }
                if(matrix[i][j] < min) {
                    min = matrix[i][j];
                    minI = i;
                    minJ = j;
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] == min && (i == minI && j == minJ)) {
                    matrix[i][j] = max;
                }
                if(matrix[i][j] == max && (i == maxI && j == maxJ)) {
                    matrix[i][j] = min;
                }
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
}
