package Strategy_Design_Pattern.PaymentStrategy;

public class LocalWalletPaymentStrategy implements PaymentStrategy {
    private final String mobileNumber;
    private final String currency;

    public LocalWalletPaymentStrategy(String mobileNumber, String currency){
        this.mobileNumber = mobileNumber;
        this.currency = currency;
    }

    @Override
    public void performPayment(int amount) {
        System.out.println("Initiating Payment via Local Wallet Channel for currency " + this.currency + " and mobile number - " + this.mobileNumber + " for amount - "+amount);
        System.out.println("Payment via Local Wallet successful!");
    }
}
