import model.MenuItem;
import model.Order;
import model.Restaurant;
import model.User;
import paymentStrategy.UPIPaymentStrategy;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ZomatoApp zomatoApp = new ZomatoApp();

        User user = new User("Electronic City","Deepa");
        System.out.println("User : "+user.getName() + " is active");

        List<Restaurant> restaurantList = zomatoApp.searchRestaurant("Electronic City");

        if(restaurantList.isEmpty())
            System.out.println("No restaurant found!!!");

        System.out.println("Found restaurants : ");
        for(Restaurant restaurant:restaurantList)
            System.out.println(" - "+restaurant.getName());

        zomatoApp.selectRestaurant(user,restaurantList.getFirst());
        System.out.println("Selected restaurant : "+ user.getCart().getRestaurant().getName());

        zomatoApp.addToCart(user,"TT001");
        zomatoApp.addToCart(user,"TT004");
        zomatoApp.printUserCart(user);
        Order order = zomatoApp.checkOutNow(user,"DELIVERY",new UPIPaymentStrategy("drpnsngh14@okicici"));
        zomatoApp.payForOrder(user,order);
        zomatoApp=null;
        user=null;
    }
}