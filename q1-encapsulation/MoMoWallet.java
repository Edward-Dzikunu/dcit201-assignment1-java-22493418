
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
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
            throw new IllegalArgumentException("Invalid phone number.");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }



    // Adds money to the wallet
    public boolean deposit(double amount) {

        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }




    // Removes money from the wallet after checking the security rules
    public boolean withdraw(double amount, String pin) {

        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }


    // Transfers money to another wallet
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {

            if (to.deposit(amount)) {
                return true;
            }

            // Restore the sender if the receiver rejects the deposit
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
        }

        return false;
    }



    // Changes the wallet PIN
    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    // Returns the wallet owner's name
    public String getOwnerName() {
        return ownerName;
    }

    // Returns the registered phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Returns the current wallet balance
    public double getBalance() {
        return balance;
    }

    // Returns the number of successful transactions
    public int getTransactionCount() {
        return transactionCount;
    }

    // Returns a masked version of the phone number
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    // Displays wallet information
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }



    
}
