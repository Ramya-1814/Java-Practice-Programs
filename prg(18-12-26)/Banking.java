
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Savings: Minimum balance of Rs.5000 required.");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (balance - amount >= -50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Current: Overdraft limit exceeded.");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {

        if (amount <= balance + 2000) {
            balance = balance + 2000 - amount;
            return balance;
        } else {
            System.out.println("Senior Citizen: Withdrawal limit exceeded.");
            return balance;
        }
    }
}

public class Banking {
    public static void main(String[] args) {

        BankAccount acc;

        acc = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: Rs." +
                acc.withdraw(50000));

        acc = new CurrentAccount(102, 20000);
        System.out.println("Current Balance: Rs." +
                acc.withdraw(60000));

        acc = new SeniorCitizenAccount(103, 20000);
        System.out.println("Senior Citizen Balance: Rs." +
                acc.withdraw(22000));
    }
}
