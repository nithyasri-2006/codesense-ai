public class Sample {

    public static String login(String user, String password) {
        if(user.equals("admin") && password.equals("1234")) {
            return "Login Success";
        }
        return "Login Failed";
    }

    public static int divide(int a, int b) {
        return a / b;
    }
}