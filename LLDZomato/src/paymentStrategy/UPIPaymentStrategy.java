package paymentStrategy;

public class UPIPaymentStrategy implements IPaymentStrategy {
    private String upiid;

    public UPIPaymentStrategy(String upiid) {
        this.upiid = upiid;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid : ₹"+amount + " through UPI-ID : "+upiid);
    }
}
