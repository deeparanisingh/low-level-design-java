package paymentStrategy;

public class CreditCardPaymentStrategy implements IPaymentStrategy {
    private String cardNumber;

    public CreditCardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid : ₹"+amount + " through creditcard : "+cardNumber);
    }
}
