package part8_abstractclass;

public class EMIPayment extends Payment{
    int months;

    public EMIPayment(double amount, String payerName,int months) {
        super(amount, payerName);
        this.months = months;
    }

    @Override
    void processPayment() {
        double monthly = amount / months;
        System.out.println("EMI payment initialized: "+ months + " months. Monthly installment: Rs."+ String.format("%2f",monthly));
    }
}
