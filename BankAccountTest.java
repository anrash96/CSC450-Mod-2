// BankAccountTest.java
// Anita Rashidian
// CSC 372
// Bank Account and Checking Account
// Test class for BankAccount and CheckingAccount.
// It checks deposits, withdrawals, the overdraft fee
// and invalid amounts.

public class BankAccountTest {
    public static void main(String[] args) {

        // test 1: BankAccount superclass
        // checks the constructor (balance starts at 0), deposit()
        // withdrawal () and accountSummary().
        // expected final balance: 500.00 -125.50 = 374.50
        System.out.println("=== Test 1: Bank Account deposit and withdrawal ===");
        BankAccount savings = new BankAccount();
        savings.setFirstName("Eric");
        savings.setLastName("Cartman");
        savings.setAccountID(1001);
        System.out.printf("Starting balance: $%.2f%n", savings.getBalance());
        savings.deposit(500.00);
        savings.withdrawal(125.50);
        savings.accountSummary();
        System.out.println();

        // test 2: Checking Account normal withdrawal (no overdraft)
        // deposit 200, withdraw 50. no fee should be charged
        // expected balance: 150.00, interest rate 1.50%
        System.out.println("=== Test 2: Checking Account normal withdrawal ===");
        CheckingAccount checking = new CheckingAccount(1.5);
        checking.setFirstName("Randy");
        checking.setLastName("Marsh");
        checking.setAccountID(3003);
        checking.deposit(200.00);
        checking.processWithdrawal(50.00);
        checking.displayAccount();
        System.out.println();

        // test 3: Checking Account overdraft
        // withdraw 200 from a balance of 150 which overdraws the account
        // expected balance after fee is -80.00
        System.out.println("=== Test 3: Checking Account overdraft ===");
        checking.processWithdrawal(200.00);
        checking.displayAccount();
        System.out.println();

        // test 4: withdraw the exact balance
        // balance reaches exactly 0
        // expected balance is 0
        System.out.println("=== Test 4: Withdraw exact balance ===");
        CheckingAccount exact = new CheckingAccount(2.0);
        exact.setFirstName("Butters");
        exact.setLastName("Stotch");
        exact.setAccountID(6006);
        exact.deposit(100.00);
        exact.processWithdrawal(100.00);
        exact.displayAccount();
        System.out.println();

        // test 5: Invalid amounts
        // A negative deposit and a zero withdrawal should both be rejected
        // and balance should stay at 0.00
        System.out.println("=== Test 5: Invalid amounts ===");
        exact.deposit(-20.00);
        exact.processWithdrawal(0);
        System.out.printf("Balance unchanged: $%.2f%n", exact.getBalance());


    }
}
