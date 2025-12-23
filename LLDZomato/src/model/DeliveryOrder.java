package model;

public class DeliveryOrder extends Order {
    private String userAddress;

    public DeliveryOrder() {
        this.userAddress = null;
    }

    @Override
    public String getType() {
        return "Delivery";
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }
}
