    package Module_2.Week_1.Method;

public class Task16 {
    public static void main(String[] args) {
    }
    public static void printMinAndMax(int[] array){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            if(array[i] > max) {
                max = array[i];
            }
            if(array[i] < min) {
                min = array[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}
