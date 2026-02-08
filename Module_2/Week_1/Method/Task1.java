package Module_2.Week_1.Method;

public class Task1 {
    public static void main(String[] args) {

    }
    public static int maxInt(int a, int b, int c) {
        int max = Integer.MIN_VALUE;
        int[] array = {a, b, c};

        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
}
