package Module_2.Week_1.Method;

public class Task4 {
    public static void main(String[] args) {
        System.out.println(palindrome("Orman"));
    }
    public static String palindrome(String str){
        String strPalindrome = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            strPalindrome += str.charAt(i);
        }
        if(str.equals(strPalindrome)) {
            return "YES";
        } else {
            return "NO";
        }
    }
}
