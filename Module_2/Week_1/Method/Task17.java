    package Module_2.Week_1.Method;

public class Task17 {
    public static void main(String[] args) {
    }
    public static double operate(int a, int b, char c){
        double result = 0.0;
        if(c == '+') {
            return result = a + b;
        } else if(c == '-') {
            return result = a - b;
        } else if(c == '*') {
            return result = a * b;
        } else if(c == '/') {
            return result = (double) a / b;
        } else {
            return 0;
        }
    }
}
