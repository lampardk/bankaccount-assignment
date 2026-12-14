public class Simulation {
    public static void main() {
        Savings svg = new Savings(1234, "Kevin", 6789);
        Current current = new Current(463, "Jules", 01111);
        Fixed fxd = new Fixed(7892453, "bhfvfb", 6743);

        System.out.println("-------------Current Account testing---------------");
        System.out.println("Initial Balance: " + current.getBalance());
        current.withdraw(500);
        current.deposit(5000);
        current.calculateInterest(3);
        current.withdraw(78.647f);
        System.out.println("Final Balance " + current.getBalance() + "\n -----------------------");
        current.displayHistory();
        System.out.println("Account Info: ");
        current.displayAccInfo();

        System.out.println("------Saving Account testing-----------");
        System.out.println("Intial balance: " + svg.getBalance());
        svg.withdraw(500);
        svg.deposit(5000);
        svg.calculateInterest(3);
        svg.withdraw(10001);
        System.out.println("Final Balance " + svg.getBalance() + "\n -----------------------");
        svg.displayHistory();
        System.out.println("Account Info: ");
        svg.displayAccInfo();

        
        System.out.println("------Fixed Account testing-----------");
        System.out.println("Intial balance: " + fxd.getBalance());
        fxd.withdraw(500);
        fxd.deposit(5000);
        fxd.calculateInterest(3);
        fxd.withdraw(78.65f);
        System.out.println("Final Balance " + fxd.getBalance() + "\n -----------------------");
        fxd.displayHistory();
        System.out.println("Account Info: ");
        fxd.displayAccInfo();
    }
}
