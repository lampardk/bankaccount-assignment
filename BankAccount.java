import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {
    int accNo;
    int id;
    float balance;
    String name;
    List<String> history;
    public BankAccount(int accNo, String name, int id) { // Constructor. 
        this.accNo  = accNo;
        this.name = name;
        this.id = id;
        this.balance = 0; // Reference the current object instance. 
        this.history = new ArrayList<>(); 
    }

    public float getBalance() { // Getter. 
        return this.balance;
    }

    public void deposit(float amount) {
        this.balance += amount;
        history.add("Deposited " + amount);
    }

    public void withdraw(float amount) {
        if(amount>this.balance) {
            System.out.println("Insufficient Balance! Your current balance is " + this.balance);
            history.add("Withdrawal Attempt failed Amount: " + amount);
        } else if(amount<1) {
            System.out.println("Error Cannot withrdaw amount " + amount);
            history.add("Withdrawal Attempt failed Amount: " + amount);
        } else {
            this.balance -= amount;
            history.add("Withdrew " + amount);
        }
    }

    public void displayHistory() {
        for(String record: history) {
            System.out.println(record);
        }
    }

    public void displayAccInfo() {
        System.out.println("Name: " + this.name + " | ID: " + this.id + " | Acc No.: " + this.accNo);
    }
}
