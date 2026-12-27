/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 1 - Encapsulation
 */

package Q1_Encapsulation;

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
            "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
            "Kojo Asante", "0559876543", "5678"
        );

        // 1. Valid deposit
        wallet1.deposit(3000);
        System.out.println("Valid deposit completed.");

        // 2. Invalid deposit
        wallet1.deposit(-100);
        System.out.println("Invalid deposit attempted.");

        // 3. Withdrawal with wrong PIN
        wallet1.withdraw(500, "9999");
        System.out.println("Wrong PIN withdrawal attempted.");

        // 4. Successful withdrawal
        wallet1.withdraw(500, "1234");
        System.out.println("Successful withdrawal completed.");

        // 5. Transfer is not available in the current MoMoWallet class.

        // 6. Withdrawal larger than balance
        System.out.println("Excess withdrawal:");
        wallet1.withdraw(5000, "1234");

        // 7. Withdrawal that breaks daily limit
        System.out.println("Daily limit test:");
        wallet1.withdraw(4000, "1234");

        // 8. Change PIN
        wallet1.changePin("1234", "4321");
        System.out.println("PIN change attempted.");

        // 9. Invalid phone number
        try {
            new MoMoWallet(
                "Kofi Mensah", "123456", "1234"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // 10. Print final wallet details
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
