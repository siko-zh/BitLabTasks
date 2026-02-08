package Module_2.Week_1.Method;

public class Task8 {
    public static void main(String[] args) {
    }
    public static void replace(int array[][]){
        int[] temp = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if(i == 0) {
                    temp[i] = array[i][j];
                    array[i][j] = array[array.length-1][j];
                    array[array.length-1][j] = temp[i];
                }
            }
        }

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
