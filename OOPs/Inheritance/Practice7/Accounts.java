package OOPs.Inheritance.Practice7;

class BankAccount{
    final void showBalance(){
        System.out.println("Your Balance is : 50000");
    }
}

class SavingAccount extends BankAccount{

//    void showBalance(){             // Can not override the final method in Java
//        System.out.println("Your balance is: 10000");
//    }
}

public class Accounts {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount();

        sa.showBalance();
    }
}
