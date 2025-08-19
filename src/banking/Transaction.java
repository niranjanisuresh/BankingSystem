package banking;

import java.util.Date;

public class Transaction {
    private final Date timestamp;
    private final String type;
    private final double amount;
    private final int sourceAccountNumber;
    private final Integer targetAccountNumber; // Nullable

    public Transaction(String type, double amount, int sourceAccountNumber, Integer targetAccountNumber) {
        this.timestamp = new Date();
        this.type = type;
        this.amount = amount;
        this.sourceAccountNumber = sourceAccountNumber;
        this.targetAccountNumber = targetAccountNumber;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public int getSourceAccountNumber() {
        return sourceAccountNumber;
    }

    public Integer getTargetAccountNumber() {
        return targetAccountNumber;
    }

    @Override
    public String toString() {
        return timestamp + " | " + type + " | Amount: " + amount +
                " | From: " + sourceAccountNumber +
                (targetAccountNumber != null ? " | To: " + targetAccountNumber : "");
    }
}
