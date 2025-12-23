package factory;

import model.Cart;
import model.MenuItem;
import model.Restaurant;
import model.User;
import model.DeliveryOrder;
import model.Order;
import model.PickupOrder;
import paymentStrategy.IPaymentStrategy;
import utils.TimeUtils;

import java.util.List;

public class NowOrderFactory implements IOrderFactory{
    @Override
    public Order createOrder(Restaurant restaurant, User user, Cart cart, List<MenuItem> items, IPaymentStrategy paymentStrategy, String orderType) {
        Order order = null;
        if(orderType.equalsIgnoreCase("DELIVERY")){
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order=deliveryOrder;
        } else {
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurantAddress(restaurant.getLoc());
            order=pickupOrder;
        }
        order.setRestaurant(restaurant);
        order.setUser(user);
        order.setTotal(cart.totalPrice());
        order.setItems(items);
        order.setPaymentStrategy(paymentStrategy);
        order.setSchedule(TimeUtils.getCurrentTime());
        return order;
    }
}
