package Module_2.Week_1.Method;

public class Task9 {
    public static void main(String[] args) {
    }
    public static void show(int array[]){
        for (int i = 0; i < array.length; i++) {
            if(array[i] == 23) {
                break;
            } else if(array[i] % 2 != 0){
                System.out.println(array[i]);
            }
        }
    }
}
