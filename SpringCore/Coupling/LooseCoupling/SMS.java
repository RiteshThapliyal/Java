package Spring.Coupling.LooseCoupling;

public class SMS implements NotificationService{
    public void send (String message) {
        System.out.println("SMS " + message);
    }
}
