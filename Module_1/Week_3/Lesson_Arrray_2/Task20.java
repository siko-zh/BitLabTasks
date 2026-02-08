package Module_1.Week_3.Lesson_Arrray_2;

import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        int[] tempArr1 = new int[n];
        int[] tempArr2 = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
                if(i == 0) {
                    tempArr1[j] = matrix[i][j];
                }
                if(i == n - 1) {
                    tempArr2[j] = matrix[i][j];
                }
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(i == 0) {
                    matrix[i][j] = tempArr2[j];
                }
                if(i == matrix.length - 1) {
                    matrix[i][j] = tempArr1[j];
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
