package banking;

public class Main {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount(
            "ACC001",
            "John Doe",
            "Savings",
            10000
        );

        BankAccount account2 = new BankAccount(
            "ACC002",
            "Mary Wanjiku",
            "Current",
            15000
        );

        BankAccount account3 = new BankAccount();

        System.out.println("===== INITIAL ACCOUNT DETAILS =====");

        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();

        System.out.println("\n===== GETTERS =====");

        System.out.println("Account Number: " +
                account1.getAccountNumber());

        System.out.println("Account Holder: " +
                account1.getAccountHolder());

        System.out.println("Account Type: " +
                account1.getAccountType());

        System.out.println("Balance: KSh " +
                account1.getBalance());

        System.out.println("\n===== SETTERS =====");

        account1.setAccountHolder("John Doe");

        account1.setAccountType("Savings");

        System.out.println("Updated Account Holder: " +
                account1.getAccountHolder());

        System.out.println("Updated Account Type: " +
                account1.getAccountType());
        System.out.println("\n===== DEPOSIT =====");

        account1.deposit(5000);


        System.out.println("\n===== WITHDRAWAL =====");

        account1.withdraw(2000);

        System.out.println("\n===== INVALID TRANSACTIONS =====");

        account1.deposit(-500);

        account1.withdraw(-1000);

        account1.withdraw(50000);


        System.out.println("\n===== FINAL ACCOUNT DETAILS =====");

        account1.displayAccountDetails();

        account2.displayAccountDetails();

        account3.displayAccountDetails();

    }
}

