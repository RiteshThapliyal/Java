package OOPs.Encapsulation;

public class BankAccount {

    private String accountNumber;

    private String accountHolderName;

    private int balance;

    public void withdraw (int withdrawMoney){
        if (this.balance < withdrawMoney){
            System.out.println("Balance is Low");
            System.out.println("Amount is larger than the Current Balance");
            System.out.println("Can not Withdraw, Sorry!");
        }
        else if (withdrawMoney <= 0){
            System.out.println("Invalid Withdraw");
        }
        else {
            this.balance -= withdrawMoney;
            System.out.println("Collect your Money");
        }
    }

    public void deposit(int depositMoney){
        if (depositMoney <= 0){
            System.out.println("Invalid Deposit");
        }
        else {
            this.balance += depositMoney;
            System.out.println("Money Deposited");
        }
    }
}
