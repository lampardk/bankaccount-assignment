public class Current extends BankAccount {
    public Current(int accNo, String name, int id) {
        super(accNo, name, id);
    }

    public void calculateInterest(float years) {
        System.out.println("No intrest gained in a current account");
    }

    // @Override 
    // public void deposit(float amount) {
    //     super.deposit(amount);
    // }
    // @Override 
    // public void withdraw(float amount) {
    //     super.withdraw(amount);
    // }
    // @Override 
    // public float getBalance() {
    //     super.getBalance();
    // }
}