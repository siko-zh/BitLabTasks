    package Module_2.Week_1.Method;

public class Task20 {
    public static void main(String[] args) {
        System.out.println(getSeason(3));
        System.out.println(getSeason(6));
    }
    public static String getSeason(int m){
        if(m < 3) {
            return "Winter";
        } else if (m < 6) {
            return "Spring";
        } else if (m < 9) {
            return "Summer";
        } else if (m < 12) {
            return "Autumn";
        } else {
            return "";
        }
    }
}
