package Module_1.Week_3.Lesson_Arrray_2;

    import java.util.Scanner;

    public class Task10 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] matrix = new int[n][m];
            int sum = 0;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    if(i % 2 == 0 && j % 2 == 0) {
                        sum += matrix[i][j];
                    }
                }
            }
            System.out.println(sum);

        }
    }
