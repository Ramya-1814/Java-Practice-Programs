
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Normal constructor
    SavingsAccount(int accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {

        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(SavingsAccount old) {
        super(old.accountNumber, old.holderName, old.balance);
        this.interestRate = old.interestRate;
        this.minimumBalance = old.minimumBalance;
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected: Minimum balance required");
        }
    }

    // Interest calculation
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {

        SavingsAccount a1 =
            new SavingsAccount(101, "Arun", 10000, 5, 2000);

        // Create exact duplicate
        SavingsAccount a2 = new SavingsAccount(a1);

        System.out.println("Copied Account Details:");
        a2.display();

        System.out.println("\nWithdrawal Tests:");

        a2.withdraw(3000);  // Successful
        a2.withdraw(6000);  // Rejected

        System.out.println("\nAfter Interest:");
        a2.creditInterest();

        a2.display();
    }
}
