package Strategy_Design_Pattern;

import Strategy_Design_Pattern.PaymentStrategy.BankTransferPaymentStrategy;
import Strategy_Design_Pattern.PaymentStrategy.CardPaymentStrategy;
import Strategy_Design_Pattern.PaymentStrategy.LocalWalletPaymentStrategy;

public class Main {
    public static void main(String[] args) {
        PaymentPortal p1 = new PaymentPortal(new BankTransferPaymentStrategy("010192928383", "INR"));
        p1.performTransaction(10);

        PaymentPortal p2 = new PaymentPortal(new LocalWalletPaymentStrategy("+918960711654", "INR"));
        p2.performTransaction(1000);

        PaymentPortal p3 = new PaymentPortal(new CardPaymentStrategy("003900390039", "123", "10", "04", "EUR"));
        p3.performTransaction(100);
    }
}
