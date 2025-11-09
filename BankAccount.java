public class BankAccount {
   
    private String accountNumber;
    private double balance;

   
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    
    public String getAccountNumber() {
        return accountNumber;
    }

 
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

 
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {  
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }

    
    public static void main(String[] args) {
        
        BankAccount account1 = new BankAccount("123456789", 1000.50);

        
        System.out.println("Initial Account Details:");
        account1.displayAccountInfo();

       
        account1.setAccountNumber("987654321");
        account1.setBalance(2500.75);

       
        System.out.println("\nUpdated Account Details:");
        account1.displayAccountInfo();

        
        account1.setBalance(-500); 
    }
}