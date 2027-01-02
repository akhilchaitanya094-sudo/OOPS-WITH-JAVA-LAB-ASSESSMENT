public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("D. Harijeeth", 5000);

        System.out.println("BANK ACCOUNT TESTING");
        System.out.println("--------------------");

        System.out.println("Account Holder: "
                + account.getAccountHolder());

        System.out.println("Initial Balance: "
                + account.getBalance());

        // Test 1: Valid deposit
        account.deposit(1000);
        System.out.println("\nAfter depositing 1000: "
                + account.getBalance());

        // Test 2: Valid withdrawal
        account.withdraw(2000);
        System.out.println("After withdrawing 2000: "
                + account.getBalance());

        // Test 3: Attempt to set negative balance
        try {
            account.setBalance(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("\nRejected: " + e.getMessage());
        }

        // Test 4: Attempt excessive withdrawal
        try {
            account.withdraw(10000);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Test 5: Attempt negative deposit
        try {
            account.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("\nFinal Balance: "
                + account.getBalance());

        if (account.getBalance() >= 0) {
            System.out.println("TEST PASSED: "
                    + "Balance invariant maintained.");
        }
    }
}
