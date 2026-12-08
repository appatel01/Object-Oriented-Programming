package abstraction;

abstract class Payments{
    abstract void pay(double amount);
}

class UPI extends Payments{
    @Override 
    void pay(double amount){
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

class CARD extends Payments{
    @Override
    void pay(double amount){
        System.out.println("Paid Rs." + amount + " using CARD");
    }
}

public class Payment {
    public static void main(String[] args){
        UPI upi = new UPI();
        upi.pay(90802.10);

        CARD card = new CARD();
        card.pay(100000.10);
    }
}
