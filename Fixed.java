public class Fixed extends BankAccount {
    float rate = 0.1f;
    public Fixed(int accNo, String name, int id) {
        super(accNo, name, id);
    }

    @Override 
    public void withdraw(float amount) {
        System.out.println("Cannot withdraw from a fixed deposit account");
        history.add("Withdrawal Attempt failed Amount: " + amount);
    }

    public void calculateInterest(float years) {
        float interest = this.balance * rate * years;
        System.out.println("Your interest gained over " + years + " is " + interest + " Total = " + (this.balance+=interest));
    }
}
