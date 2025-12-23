public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount myAccount = new BankAccount("123456789", "Michael Scott", 1000.00);

    
        myAccount.displayAccountDetails();

        
        System.out.println("\n--- Testing Deposit ---");
        myAccount.deposit(500.00);
        System.out.println("New Balance after deposit: $" + myAccount.getBalance());

        
        System.out.println("\n--- Testing Successful Withdrawal ---");
        myAccount.withdraw(250.00);
        System.out.println("New Balance after withdrawal: $" + myAccount.getBalance());

    
        System.out.println("\n--- Testing Failed Withdrawal ---");
        myAccount.withdraw(2000.00); 
        System.out.println("Balance remains: $" + myAccount.getBalance());

        
        System.out.println("\n--- Testing Edge Cases ---");
        myAccount.deposit(-100.00);
        myAccount.withdraw(-50.00);
    }
}
