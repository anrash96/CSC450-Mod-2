// CheckingAccount.java
// Anita Rashidian
// CSC 372
// Bank Account and Checking Account
// Subclass of BankAccount that models a checking account.
// It adds an interest rate and allows overdraft withdrawals
// and charges a 30 dollar fee.

public class CheckingAccount extends BankAccount{

    // fee charged every time a withdrawal overdraws the account
    public static final double OVERDRAFT_FEE = 30.00;

    // annual interest rate stored as a percent
    private double interestRate;

    // create checking account with a zero balance and 0% interest rate
    public CheckingAccount () {
        super(); //call the BankAccount constructor
        interestRate = 0.0;
    }

    public CheckingAccount(double interestRate) {
        super(); // call the BankAccount constructor
        this.interestRate = interestRate;
    }

    //returns the interest rate
    public double getInterestRate() {
        return interestRate;
    }

    //withdraws money from checking account allowing overdrafts. If the withdrawal
    // amount leaves the balance below 0 a 30 dollar over draft fee is also
    // subtracted and the negative balance is displayed with a message for the fee

    public void processWithdrawal(double amount) {
        //reject zero or negative amounts before doing anything else
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        System.out.printf("Withdrawing $%.2f...%n", amount);

        //use inherited withdrawal() method because balance is private
        // in BankAccount and cannot be changed directly from this class
        withdrawal(amount);

        // check if the withdrawal overdrew the account
        if (getBalance() < 0) {
            //charge overdraft fee by withdrawing it from the balance
            withdrawal(OVERDRAFT_FEE);

            // tell the user a fee was assessed and show the negative balance
            System.out.printf("A $%.2f overdraft fee has been assessed.%n", OVERDRAFT_FEE);
            System.out.printf("New balance(after fee): -$%.2f%n", -getBalance());
        }
        else {
            // No overdraft so show the new balance
            System.out.printf("New balance: $%.2f%n", getBalance());
        }
    }

    // display all of the superclass attributes (name, account ID, balance)
    // and then the checking accounts interest rate

    public void displayAccount() {
        accountSummary(); // reuse the superclass method for the shared fields
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
        System.out.println("-----");
    }
}
