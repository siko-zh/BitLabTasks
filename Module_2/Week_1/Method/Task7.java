package Module_2.Week_1.Method;

public class Task7 {
    public static void main(String[] args) {
    }
    public static double getAverage(int array[]){
        int count = 0;
        double sum = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0) {
                sum += array[i];
                count++;
            }
        }
        return sum / count;
    }
}
