
package banking;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    private static int accountCounter = 1;

    public BankAccount() {
        this.accountNumber = "DEFAULT" + accountCounter++;
        this.accountHolder = "Default Customer";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        if (accountType == null ||
            !(accountType.equalsIgnoreCase("Savings") ||
              accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Account holder cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {

            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type.");
        }
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return false;
        }

        balance += amount;

        System.out.println("Deposit successful: KSh " + amount);
        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        balance -= amount;

        System.out.println("Withdrawal successful: KSh " + amount);
        return true;
    }

    public void displayAccountDetails() {

        System.out.println("\n----- BANK ACCOUNT DETAILS -----");

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: KSh " + balance);

        System.out.println("--------------------------------");
    }
}

