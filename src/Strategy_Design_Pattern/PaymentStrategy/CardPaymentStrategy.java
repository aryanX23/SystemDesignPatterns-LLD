package Strategy_Design_Pattern.PaymentStrategy;

public class CardPaymentStrategy implements PaymentStrategy{
    private final String cardNumber;
    private final String cvv;
    private final String expiryDate;
    private final String expiryMonth;
    private final String currency;

    public CardPaymentStrategy(String cardNumber, String cvv, String expiryDate, String expiryMonth, String currency){
        this.cardNumber = cardNumber;
        this.currency = currency;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
        this.expiryMonth = expiryMonth;
    }

    @Override
    public void performPayment(int amount) {
        System.out.println("Initiating Payment via Card Channel for currency " + this.currency + " and card number - " + this.cardNumber + " for amount - "+amount);
        System.out.println("Validating cvv number - " + this.cvv + " and expiry date/month - " +this.expiryDate+"/"+this.expiryMonth);
        System.out.println("Payment via card successful!");
    }
}
