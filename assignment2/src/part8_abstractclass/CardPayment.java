package part8_abstractclass;

public class CardPayment extends Payment{

    String cardNumber;
    String bankName;

    public CardPayment(double amount, String payerName,String cardNumber,String bankName) {
        super(amount, payerName);
        this.cardNumber = cardNumber;
        this.bankName = bankName;
    }


    @Override
    void processPayment() {

        String maskedCard = "****" + cardNumber.substring(cardNumber.length()-4);
        System.out.println("Card (" + bankName + ") payment of Rs."+ amount + " processing for Card "+ maskedCard);
    }
}
