package Module_1.Week_3.Lesson_Arrray_2;

import java.util.Scanner;

public class Task12 {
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
        int indexI = 0;
        int indexJ = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] > max) {
                    max = matrix[i][j];
                    indexI = i;
                    indexJ = j;
                }
            }
        }
        System.out.println(max);
        System.out.println(indexI + " " + indexJ);
    }
}
