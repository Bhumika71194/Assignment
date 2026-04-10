package part8_abstractclass;

abstract class Payment {
    double amount;
    String payerName;

    public Payment(double amount, String payerName) {
        this.amount = amount;
        this.payerName = payerName;
    }

    abstract void processPayment();

    void displayReceipt(){
        System.out.println("Receipt for: "+ payerName+ ", Amount: Rs." + amount + ", Status: Processed");
    }
}


