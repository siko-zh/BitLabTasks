package Module_2.Week_1.Method;

public class Task15 {
    public static void main(String[] args) {
    }
    public static void printUniqueElements(int[] array){
        for (int i = 0; i < array.length; i++) {
            int count = 1;
            for (int j = 0; j < array.length; j++) {
                if(i != j && array[i] == array[j]) {
                    count++;
                }
            }
            if(count == 1) {
                System.out.print(array[i]);
            }
        }
    }
}
