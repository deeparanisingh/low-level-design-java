package model;

public class PickupOrder extends Order {
    private String restaurantAddress;

    public PickupOrder() {
        restaurantAddress=null;
    }

    @Override
    public String getType() {
        return "Pickup";
    }

    public String getRestaurantAddress() {
        return restaurantAddress;
    }

    public void setRestaurantAddress(String restaurantAddress) {
        this.restaurantAddress = restaurantAddress;
    }
}
