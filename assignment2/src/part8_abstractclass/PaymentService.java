package part8_abstractclass;

public class PaymentService {
    static void main(String[] args) {

        Payment[] payments = {
          new CashPayment(500.0,"Ram"),
          new CardPayment(2000.0,"Shyam","123456789","HDFC"),
          new UPIPayment(150.0,"Shiv","user@upi"),
          new EMIPayment(10000.0,"Datt",12)
        };

        for(Payment p : payments){
            p.processPayment();
            p.displayReceipt();
            System.out.println();
        }
    }
}
