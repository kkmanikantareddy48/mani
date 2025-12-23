class BankAccount {
    // 1. Private variables (Encapsulation: data is hidden)
    private String accountNumber;
    private String name;
    private double balance;

    // Constructor to initialize the BankAccount object
    public BankAccount(String accountNumber, String name, double initialBalance) {
        this.accountNumber = accountNumber;
        this.name = name;
        // Ensure initial balance is not negative
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0.0;
            System.out.println("Warning: Initial balance cannot be negative. Setting balance to 0.0.");
        }
    }

    // 2. Public methods (Controlled access)

    /**
     * Deposits a specified amount into the account.
     * @param amount The amount to deposit.
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. Amount: $" + amount);
        } else {
            System.out.println("Deposit failed. Amount must be positive.");
        }
    }

    /**
     * With
     
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed. Amount must be positive.");
        } else if (amount > balance) { 
            System.out.println("Withdrawal failed. Insufficient balance.");
            System.out.println("Current Balance: $" + balance + ", Attempted Withdrawal: $" + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. Amount: $" + amount);
        }
    }



     
    public double getBalance() {
        return balance;
    }

    
    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.println("Current Balance: $" + getBalance());
        System.out.println("-----------------------");
    }
}
