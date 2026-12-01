import transaction.Account;
import reports.ReportGenerator;

public class MainApp {
    public static void main(String[] args) {

        System.out.println("Creating account ACC1001 with initial balance $500.00...");
        Account myAccount = new Account("ACC1001",500.00);
        ReportGenerator.generateReport(myAccount);
        
        System.out.println("\n--- Performing Deposit ---");
        myAccount.deposit(250.50);
        ReportGenerator.generateReport(myAccount);

  
        System.out.println("\n--- Performing Withdrawal ---");
        myAccount.withdraw(250.49);
        ReportGenerator.generateReport(myAccount);

      
        System.out.println("\n withdrawing");
        myAccount.withdraw(1000.00); 
    }
}
