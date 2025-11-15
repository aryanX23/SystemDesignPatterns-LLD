package Strategy_Design_Pattern;

import Strategy_Design_Pattern.PaymentStrategy.PaymentStrategy;

public class PaymentPortal {
    private final PaymentStrategy paymentStrategy;

    PaymentPortal(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void performTransaction(int amount){
        this.paymentStrategy.performPayment(amount);
    }
}
