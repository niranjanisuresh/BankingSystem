package banking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingSystem {
    private final List<Customer> customers = new ArrayList<>();
    private final List<Account> accounts = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private int customerIdCounter = 1;
    private int accountNumberCounter = 1000;

    public static void main(String[] args) {
        new BankingSystem().run();
    }

    private void run() {
        while (true) {
            System.out.println("\n1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Apply Interest");
            System.out.println("7. Transaction History");
            System.out.println("8. Check Balance");
            System.out.println("9. Exit");
            System.out.print("Select option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> createCustomer();
                case 2 -> createAccount();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> transfer();
                case 6 -> applyInterest();
                case 7 -> printTransactionHistory();
                case 8 -> checkBalance();
                case 9 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void createCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.next();
        Customer customer = new Customer(name, customerIdCounter++);
        customers.add(customer);
        System.out.println("Customer created with ID: " + customer.getCustomerId());
    }

    private void createAccount() {
        System.out.print("Enter customer ID: ");
        int custId = scanner.nextInt();
        Customer customer = findCustomerById(custId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");
        int type = scanner.nextInt();

        Account account;
        if (type == 1) {
            System.out.print("Enter interest rate (e.g., 0.03 for 3%): ");
            double rate = scanner.nextDouble();
            account = new SavingsAccount(accountNumberCounter++, customer, rate);
        } else if (type == 2) {
            account = new CheckingAccount(accountNumberCounter++, customer);
        } else {
            System.out.println("Invalid account type.");
            return;
        }

        accounts.add(account);
        System.out.println("Account created with number: " + account.getAccountNumber());
    }

    private Customer findCustomerById(int id) {
        return customers.stream()
                .filter(cust -> cust.getCustomerId() == id)
                .findFirst()
                .orElse(null);
    }

    private Account findAccountByNumber(int accNum) {
        return accounts.stream()
                .filter(acc -> acc.getAccountNumber() == accNum)
                .findFirst()
                .orElse(null);
    }

    private void deposit() {
        Account acc = getAccountFromUser("Enter account number to deposit to: ");
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            acc.deposit(amount);
        }
    }

    private void withdraw() {
        Account acc = getAccountFromUser("Enter account number to withdraw from: ");
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            acc.withdraw(amount);
        }
    }

    private void transfer() {
        System.out.print("Enter source account number: ");
        int srcAccNum = scanner.nextInt();
        Account srcAcc = findAccountByNumber(srcAccNum);
        if (srcAcc == null) {
            System.out.println("Source account not found.");
            return;
        }

        System.out.print("Enter destination account number: ");
        int destAccNum = scanner.nextInt();
        Account destAcc = findAccountByNumber(destAccNum);
        if (destAcc == null) {
            System.out.println("Destination account not found.");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();

        if (srcAcc.withdraw(amount)) {
            destAcc.deposit(amount);
            srcAcc.addTransaction("Transfer Out", amount, destAccNum);
            destAcc.addTransaction("Transfer In", amount, srcAccNum);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Transfer failed due to insufficient funds.");
        }
    }

    private void applyInterest() {
        for (Account acc : accounts) {
            acc.applyInterest();
        }
        System.out.println("Interest applied to all applicable accounts.");
    }

    private void printTransactionHistory() {
        Account acc = getAccountFromUser("Enter account number to see transactions: ");
        if (acc != null) {
            var txs = acc.getTransactionHistory();
            if (txs.isEmpty()) {
                System.out.println("No transactions for this account.");
            } else {
                System.out.println("Transaction History:");
                for (Transaction tx : txs) {
                    System.out.println(tx);
                }
            }
        }
    }

    private void checkBalance() {
        Account acc = getAccountFromUser("Enter account number to check balance: ");
        if (acc != null) {
            System.out.println("Balance for account " + acc.getAccountNumber() + ": " + acc.getBalance());
        }
    }

    private Account getAccountFromUser(String prompt) {
        System.out.print(prompt);
        int accNum = scanner.nextInt();
        Account acc = findAccountByNumber(accNum);
        if (acc == null) {
            System.out.println("Account not found.");
        }
        return acc;
    }
}
