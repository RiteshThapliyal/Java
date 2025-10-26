package Spring.Coupling.TightCoupling;

public class UserMain {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.setNotificationService("Hello Ritesh");
    }
}
