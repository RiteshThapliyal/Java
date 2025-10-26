package Spring.Coupling.LooseCoupling;

public class UserService {
    public static void main(String[] args) {
        Email email = new Email();
        email.send("Email Message");

        SMS sms = new SMS();
        sms.send("SMS Message");

        // ---------> RUN TIME Polymorphism

        NotificationService email1 = new Email();
        email1.send("Hello");
    }
}
