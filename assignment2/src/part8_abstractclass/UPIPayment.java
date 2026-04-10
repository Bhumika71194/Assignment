package part8_abstractclass;

public class UPIPayment extends Payment{
    String upiId;

    public UPIPayment(double amount, String payerName, String upiId) {
        super(amount, payerName);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI payment of Rs." + amount + " for ID: "+ upiId + "....");
        System.out.println("Success");
    }
}
