package Module_2.Week_1.Method;

public class Task13 {
    public static void main(String[] args) {
    }
    public static int countVowels(String str){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            str.toLowerCase();
            if(str.charAt(i) == 'a' || str.charAt(i) == 'o' || str.charAt(i) == 'i' || str.charAt(i) == 'e' || str.charAt(i) == 'u') {
                count++;
            }
        }
        return count;
    }
}
