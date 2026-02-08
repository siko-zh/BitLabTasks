package Module_2.Week_1.Method;

public class Task14 {
    public static void main(String[] args) {
    }
    public static int count(int[] array){
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] != 0) {
                count++;
            }
        }
        return count;
    }
}
