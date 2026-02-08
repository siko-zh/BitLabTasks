package Module_2.Week_1.Method;

public class Task3 {
    public static void main(String[] args) {

    }
    public static int check(String str, char letter){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if(Character.toUpperCase(str.charAt(i)) == Character.toUpperCase(letter)) {
                count++;
            }
        }

        return count;
    }
}
