package part8_abstractclass;

public class CashPayment extends Payment{


    public CashPayment(double amount, String payerName) {
        super(amount, payerName);
    }

    @Override
    void processPayment() {
        System.out.println("Cash payment of Rs." + amount + " received.");
    }
}
