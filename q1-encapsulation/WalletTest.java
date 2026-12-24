
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 1 - Encapsulation Testing
 */

public class WalletTest {

    public static void main(String[] args) {

        // Create two mobile money wallets
        MoMoWallet ama = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet kwame = new MoMoWallet(
                "Kwame Asante", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // Test valid deposit
        System.out.println("Valid deposit: " + ama.deposit(4000));

        // Test invalid deposit
        System.out.println("Invalid deposit: " + ama.deposit(-200));

        // Test withdrawal with incorrect PIN
        System.out.println("Wrong PIN withdrawal: "
                + ama.withdraw(500, "9999"));

        // Test successful withdrawal
        System.out.println("Successful withdrawal: "
                + ama.withdraw(1000, "1234"));

        // Test successful transfer
        System.out.println("Successful transfer: "
                + ama.transfer(kwame, 500, "1234"));

                System.out.println("Additional deposit: " + ama.deposit(4000));

        // Test withdrawal greater than available balance
        // System.out.println("Insufficient balance: "
        //         + ama.withdraw(3000, "1234"));


        System.out.println("Insufficient balance: "
        + ama.withdraw(7000, "1234"));


        // Test withdrawal that exceeds the daily limit
        System.out.println("Daily limit exceeded: "
                + ama.withdraw(4000, "1234"));

        // Test successful PIN change
        System.out.println("PIN change: "
                + ama.changePin("1234", "4321"));

        // Test withdrawal with the new PIN
        System.out.println("New PIN verification: "
                + ama.withdraw(200, "4321"));

                // Test transfer to the same wallet
System.out.println("Transfer to same wallet: "
        + ama.transfer(ama, 100, "4321"));

// Test transfer to a null receiver
System.out.println("Transfer to null wallet: "
        + ama.transfer(null, 100, "4321"));

// Test incorrect old PIN
System.out.println("Incorrect old PIN: "
        + ama.changePin("1111", "2222"));

// Test invalid new PIN
System.out.println("Invalid new PIN: "
        + ama.changePin("4321", "12"));

        // Test invalid phone number
        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "Invalid User", "241234567", "1234");

            System.out.println(invalidWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Display both wallet details
        System.out.println("\n===== FINAL WALLET DETAILS =====");
        System.out.println(ama);
        System.out.println(kwame);

        // Display transaction counts
        System.out.println("\nAma transactions: "
                + ama.getTransactionCount());

        System.out.println("Kwame transactions: "
                + kwame.getTransactionCount());
    }




}
