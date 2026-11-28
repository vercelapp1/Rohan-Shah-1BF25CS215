import transaction.Account;
import reports.ReportGenerator;

public class MainApp {
    public static void main(String[] args) {
        // Initialize an account with an initial balance
        Account myAccount = new Account("ACC1001", 5000.00);

        // Perform deposit and withdrawal operations
        myAccount.deposit(1500.00);
        myAccount.withdraw(2000.00);
        myAccount.withdraw(6000.00); // Triggers insufficient funds message

        // Generate the transaction report
        ReportGenerator report = new ReportGenerator();
        report.generateReport(myAccount);
    }
}
