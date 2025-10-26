package OOPs.Inheritance.Practice2;

class PaymentMethod{
    String user;

    PaymentMethod (String user){
        this.user = user;
    }

    void pay(double amount){
        System.out.println(user + " is paying ₹" + amount);
    }

    void printRecipt(){
        System.out.println(user + " recipt is printed successfully.");
    }
}

class CreditCard extends PaymentMethod{

    CreditCard (String user){
        super(user);
    }

    @Override
    void pay(double amount){
        System.out.println(user + " paid ₹" + amount + " using Credit Card. 1.5% fee applied.");
    }

    @Override
    void printRecipt(){
        System.out.println("Recipt emailed");
    }
}

class UPI extends PaymentMethod{

    UPI (String user){
        super(user);
    }

    @Override
    void pay(double amount){
        System.out.println(user + " paid ₹" + amount + " via UPI. No extra charges.");
    }

    @Override
    void printRecipt(){
        System.out.println("Receipt sent to your UPI app.");
    }
}

class CashOnDelivery extends PaymentMethod{

    CashOnDelivery (String user){
        super(user);
    }

    @Override
    void pay(double amount){
        System.out.println(user + " will pay ₹" + amount + " in cash upon Delivery.");
    }

    @Override
    void printRecipt(){
        System.out.println("Receipt will be given at delivery.");
    }
}

public class OnlinePaymentSystem {
    public static void main(String[] args) {
        CreditCard cc = new CreditCard("Ritesh");
        UPI gpay = new UPI("Ritesh");
        CashOnDelivery cod = new CashOnDelivery("Ritesh");

        cc.pay(500);
        gpay.pay(300);
        cod.pay(700);

        cc.printRecipt();
        gpay.printRecipt();
        cod.printRecipt();
    }
}
