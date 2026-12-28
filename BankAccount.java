// BankAccount.java
// Anita Rashidian
// CSC 372
// Bank Account and Checking Account
// Superclass that models a basic bank account. It stores the account
// holder's first and last name, an account ID, the current balance
// and provides methods to deposit money, withdraw money and print a
// summary of the account.

public class BankAccount {

    // all fields are private so they can only be changed through the methods
    // below. Subclasses use public methods to access them

    private String firstName; //account holder first name
    private String lastName; // account holder last name
    private int accountID; // unique number that identifies the account
    private double balance; // amount of money in the account

    // create new bank account with starting balance of zero

    public BankAccount() {
        balance = 0.0; // every new account starts empty
    }

    //adds money to the account. dollar amount must be greater than zero

    public void deposit(double amount) {
        // reject zero or negative deposits so the balance can't be lowered
        // by depositing a negative number
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount; //add deposit to existing balance
    }

    //removes money from acct. amount must be greater than zero
    public void withdrawal (double amount) {
        //reject zero or negative withdraws
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        balance -= amount; // subtract withdrawal from existing balance
    }

    // sets account holders first name
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    //returns acct holder first name
    public String getFirstName () {
        return firstName;
    }

    //sets account holders last name
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // returns account holders last name
    public String getLastName () {
        return lastName;
    }

    // set account ID number
    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    // returns account ID
    public int getAccountID() {
        return accountID;
    }

    // returns account balance
    public double getBalance() {
        return balance;
    }

    //prints all of the accounts information
    public void accountSummary() {
        System.out.println("-----Account Summary-----");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);

        //print negative balance as -$80.00 instead of $-80.00
        if (balance < 0) {
            System.out.printf("Balance: -$%.2f%n", -balance);
        }
        else {
            System.out.printf("Balance: $%.2f%n", balance);
        }
    }
}
