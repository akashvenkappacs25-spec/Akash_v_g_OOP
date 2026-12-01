package reports;

import transaction.Account;

public class ReportGenerator {
    
    public static void generateReport(Account account) {
        System.out.println("\n===== TRANSACTION REPORT =====");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.printf("Current Balance: $%.2f%n", account.getBalance());
        System.out.println("==============================");
    }
}


