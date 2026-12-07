
class FundTransfer {

    double balance;

    // Constructor
    FundTransfer(double balance) {
        this.balance = balance;
    }

    // 1. NEFT Transfer
    void transfer(long accountNumber, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (balance >= amount) {
            balance = balance - amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Transaction Fee: 0");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount > 100000) {
            System.out.println("UPI Limit Exceeded");
        }
        else if (balance >= amount) {
            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS or NEFT Transfer
    void transfer(long accountNumber, double amount,
                  boolean isImmediate) {

        if (isImmediate == true) {

            double fee = 5;
            double gst = fee * 18 / 100;
            double total = amount + fee + gst;

            if (amount <= 0) {
                System.out.println("Invalid amount");
            }
            else if (balance >= total) {

                balance = balance - total;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Transferred Amount: " + amount);
                System.out.println("Transaction Fee: " + fee);
                System.out.println("GST: " + gst);
                System.out.println("Total Deducted: " + total);
            }
            else {
                System.out.println("Insufficient Balance");
            }
        }
        else {
            transfer(accountNumber, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobileNumber, int amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if (balance >= amount) {

            balance = balance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Transferred Amount: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // Main method
    public static void main(String[] args) {

        FundTransfer f = new FundTransfer(15000);

        f.transfer(34216587091L, 2000.0);

        f.transfer("stuart@okupi", 500.0);

        f.transfer(34216587091L, 1500.0, true);
        f.transfer(34216587091L,1500.0,false);
        f.transfer("9876543210", 3000);

        System.out.println("Remaining Balance: " + f.balance);
    }
}
