package Spring.Coupling.TightCoupling;

public class UserService {
    NotificationService notificationService = new NotificationService();
    public void setNotificationService (String message) {
        notificationService.SendSMS(message);
    }
}
