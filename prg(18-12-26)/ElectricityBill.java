class Consumer{
    int consumerNo;
    int units;

    static double rate = 5.50;
    Consumer(int consumerNo, int units){
        this.consumerNo = consumerNo;
        this.units = units;
    }

    static double calculateBill(int units){
      return units * rate;
    }

    static void changeRate(double rate){
        Consumer.rate = rate;
    }

    void displayBill(){
        double bill = units * rate;

        System.out.println("Consumer Number: " + consumerNo);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + bill );
        System.out.println();
    }
}

public class ElectricityBill{
    public static void main(String[] args){

        Consumer c1 = new Consumer(0001, 200);
        Consumer c2 = new Consumer(0002, 250);
        Consumer c3 = new Consumer(0003, 500);
        Consumer c4 = new Consumer(0004, 100);
        Consumer c5 = new Consumer(0005, 400);

        System.out.println("---Before the Rate Change---");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();
        c4.displayBill();
        c5.displayBill();
        
        System.out.println("---After the Rate Change---");
        Consumer.changeRate(6.00);
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();
        c4.displayBill();
        c5.displayBill();

        System.out.println("Individual Bill : Rs." + Consumer.calculateBill(300));

    }
}