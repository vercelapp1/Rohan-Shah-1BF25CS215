package reports;

import transaction.Account;

public class ReportGenerator {
    public void generateReport(Account account) {
        System.out.println("\n========================================");
        System.out.println("       ACCOUNT TRANSACTION REPORT       ");
        System.out.println("========================================");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Current Balance: ₹" + account.getBalance());
        System.out.println("----------------------------------------");
        System.out.println("Transaction History:");
        
        for (String record : account.getTransactionHistory()) {
            System.out.println(" - " + record);
        }
        System.out.println("========================================\n");
    }
}
