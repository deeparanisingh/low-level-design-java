package factory;

import model.Cart;
import model.MenuItem;
import model.Restaurant;
import model.User;
import model.Order;
import paymentStrategy.IPaymentStrategy;

import java.util.List;

public interface IOrderFactory {
    public Order createOrder(Restaurant restaurant, User user, Cart cart, List<MenuItem> items,
                             IPaymentStrategy paymentStrategy, String orderType);
}
