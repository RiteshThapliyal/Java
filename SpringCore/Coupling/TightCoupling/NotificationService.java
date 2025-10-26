package Spring.Coupling.TightCoupling;

public class NotificationService {
    public void SendSMS (String message) {
        System.out.println("Notification: " + message);
    }
}
