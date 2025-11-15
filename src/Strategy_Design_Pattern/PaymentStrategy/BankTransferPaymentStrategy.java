package Strategy_Design_Pattern.PaymentStrategy;

public class BankTransferPaymentStrategy implements PaymentStrategy{
    private final String accountNumber;
    private final String currency;

    public BankTransferPaymentStrategy(String accountNumber, String currency){
        this.accountNumber = accountNumber;
        this.currency = currency;
    }

    @Override
    public void performPayment(int amount) {
        System.out.println("Initiating Payment via Bank Transfer Channel for currency " + this.currency + " and account number - " + this.accountNumber + " for amount - "+amount);
        System.out.println("Payment via Bank Transfer successful!");
    }
}
