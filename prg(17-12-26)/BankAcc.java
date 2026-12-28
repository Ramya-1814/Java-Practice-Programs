class BankAcc{
    int accnumber;
    double balance;

    static double interestRate = 6.0;

    BankAcc(int accnumber, double balance){
        this.accnumber = accnumber;
        this.balance = balance;
    }

    static void changeInterest(double rate){
        interestRate = rate;
    }

    static double calculateInterest(BankAcc acc){
        return(acc.balance * interestRate)/100;
    }

    void display(){
        System.out.println("Account Number:" + accnumber);
        System.out.println("Account Balance: Rs." + balance);
        System.out.println("Interest Rate: Rs." + calculateInterest(this));
        System.out.println();
    }

    public static void main(String[] args){
        BankAcc b1 = new BankAcc(0001, 10000);
        BankAcc b2 = new BankAcc(0002, 50000);
        BankAcc b3 = new BankAcc(0003, 5000);
        BankAcc b4 = new BankAcc(0004, 7500);

        System.out.println("Interest Rate:" + interestRate + "%");
        System.out.println("---BEFORE CHANGING INTEREST---" );
        b1.display();
        b2.display();
        b3.display();
        b4.display();

        changeInterest(8.0);
        System.out.println();
        System.out.println("Interest Rate:" + interestRate + "%");
        System.out.println("---AFTER CHANGING INTEREST---" );
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}