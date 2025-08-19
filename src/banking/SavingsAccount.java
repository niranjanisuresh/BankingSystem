package banking;

public class SavingsAccount extends Account {
    private final double interestRate;

    public SavingsAccount(int accountNumber, Customer customer, double interestRate) {
        super(accountNumber, customer);
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction("Deposit", amount, null);
            System.out.println("Deposited " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            addTransaction("Withdraw", amount, null);
            System.out.println("Withdrew " + amount);
            return true;
        } else {
            System.out.println("Insufficient balance or invalid amount");
            return false;
        }
    }

    @Override
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        addTransaction("Interest", interest, null);
        System.out.println("Interest applied: " + interest);
    }
}
