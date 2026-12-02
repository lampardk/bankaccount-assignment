public class Savings extends BankAccount {
    float rate = 0.05F;
    public Savings(int accNo, String name, int id) {
        super(accNo, name, id);
    }

    @Override 
    public void withdraw(float amount) {
        if(amount>this.balance) {
            System.out.println("Insufficient Balance! Your current balance is " + this.balance);
            history.add("Withdrawal Attempt failed Amount: " + amount);
        } else if(amount>10000) {
            System.out.println("You can withdraw a maximum of 10,000 at a time! Please try again.");
            history.add("Withdrawal Attempt failed Amount: " + amount);
        } else {
            this.balance -= amount;
        }
    }

    public void calculateInterest(float years) {
        float interest = this.balance * rate * years;
        System.out.println("Your interest gained over " + years + " is " + interest + " Total = " + (this.balance +=interest));
    }
}