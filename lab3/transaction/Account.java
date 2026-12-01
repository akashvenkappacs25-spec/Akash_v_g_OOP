package transaction;

public class Account {
    private String accountNumber;
    private double balance;


    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        if(this.balance>0)
        {
        this.balance = initialBalance;
        }
    }

        public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Successfully deposited: $%.2f%n", amount);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }
    
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds.");
        } else {
            balance -= amount;
            System.out.printf("Successfully withdrew: $%.2f%n", amount);
        }
    }

 
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}






