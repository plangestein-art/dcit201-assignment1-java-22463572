package Q1_Encapsulation;

/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 1 - Encapsulation
 */

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        System.out.println("Valid deposit completed.");

        return true;
    }

    public void withdraw(double amount, String enteredPin) {
        if (!pin.equals(enteredPin)) {
            throw new SecurityException("Incorrect PIN");
        }
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            throw new IllegalArgumentException("Daily withdrawal limit exceeded");
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
    }

    public void changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            throw new SecurityException("Incorrect PIN");
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }

        pin = newPin;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    private String getMaskedPhone() {
        return phoneNumber.substring(0, 1) + "******" + phoneNumber.substring(7);
    }

    public double getBalance() {
        return balance;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public int getTransactionCount() {
        return transactionCount;
    }
    
    @Override
public String toString() {
    return String.format(
        "%s (%s): GHS %.2f",
        ownerName,
        getMaskedPhone(),
        balance
    );
}
}