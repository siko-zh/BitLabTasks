package Module_2.Week_1.Method;

public class Task6 {
    public static void main(String[] args) {
    }
    public static String check(String login, String password){
        String userLogin = "admin";
        String userPassword = "qwerty";
        if(login.equals(userLogin) && password.equals(userPassword)) {
            return "Authentication completed";
        } else {
            return "Invalid login or password";
        }
    }
}
