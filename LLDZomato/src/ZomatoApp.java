import factory.IOrderFactory;
import factory.NowOrderFactory;
import factory.ScheduleOrderFactory;
import manager.OrderManager;
import manager.RestaurantManager;
import model.*;
import paymentStrategy.IPaymentStrategy;
import services.NotificationService;

import java.util.List;

public class ZomatoApp {
    public ZomatoApp() {
        initializeRestaurant();
    }

    private void initializeRestaurant() {
        Restaurant res1 = new Restaurant("Taza Thindi","Electronic City");
        res1.addMenu(new MenuItem("TT001","Tea",12));
        res1.addMenu(new MenuItem("TT002","Dosa",40));
        res1.addMenu(new MenuItem("TT003","Noodles",80));
        res1.addMenu(new MenuItem("TT004","Pav Bhaji",40));
        res1.addMenu(new MenuItem("TT005","Veg Thali",60));

        Restaurant res2 = new Restaurant("Hyderabadi Spice","Electronic City");
        res2.addMenu(new MenuItem("HS001","Biryani",180));
        res2.addMenu(new MenuItem("HS002","Naan",60));
        res2.addMenu(new MenuItem("HS003","Chicken Kali Mirch",190));
        res2.addMenu(new MenuItem("HS004","Chilli Garlic Prawn",220));
        res2.addMenu(new MenuItem("HS005","Sweet Lassi",50));

        Restaurant res3 = new Restaurant("Box8","HSR");
        res3.addMenu(new MenuItem("B001","Chass",30));
        res3.addMenu(new MenuItem("B002","Paneer Thali",200));
        res3.addMenu(new MenuItem("B003","Mushroom Thali",220));
        res3.addMenu(new MenuItem("B004","Dal Chawal",160));
        res3.addMenu(new MenuItem("B005","Veg Thali",160));

        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        restaurantManager.addRestaurant(res1);
        restaurantManager.addRestaurant(res2);
        restaurantManager.addRestaurant(res3);
    }
    public List<Restaurant> searchRestaurant(String location){
        return RestaurantManager.getInstance().searchByLoc(location);
    }
    public void selectRestaurant(User user, Restaurant restaurant){
        Cart cart = user.getCart();
        cart.setRestaurant(restaurant);
    }
    public void addToCart(User user, String itemCode) {
        Restaurant restaurant = user.getCart().getRestaurant();
        if (restaurant == null) {
            System.out.println("Please select restaurant first!!!");
            return;
        }
        for (MenuItem item : restaurant.getMenu()) {
            if (item.getCode().equalsIgnoreCase(itemCode)) {
                user.getCart().addToCart(item);
                break;
            }
        }
    }
    public Order checkOutNow(User user,String orderType, IPaymentStrategy paymentStrategy){
        return checkOut(user,orderType,paymentStrategy,new NowOrderFactory());
    }

    public Order checkOutScheduled(User user,String orderType, IPaymentStrategy paymentStrategy, String scheduleTime){
        return checkOut(user,orderType,paymentStrategy,new ScheduleOrderFactory(scheduleTime));
    }

    private Order checkOut(User user, String orderType, IPaymentStrategy paymentStrategy, IOrderFactory orderFactory) {
        Order order =null;
        if(user.getCart().isEmpty()){
            System.out.println("Cart is empty. Please add to cat to place order");
            return null;
        }
        Cart cart = user.getCart();
        Restaurant restaurant = user.getCart().getRestaurant();
        List<MenuItem> items = user.getCart().getItems();
        order = orderFactory.createOrder(restaurant,user,cart,items,paymentStrategy,orderType);
        OrderManager.getInstance().addOrder(order);
        return order;
    }
    public void payForOrder(User user,Order order){
        if(order.processPayment()){
            NotificationService.notify(order);
            user.getCart().clearCart();
        }
    }
    public void printUserCart(User user){
        System.out.println("-------------------------------------------------------");
        System.out.println("Items in cart   : ");
        System.out.println("...........");
        for(MenuItem item : user.getCart().getItems()){
            System.out.println(item.getCode() + " : "+ item.getName() + " : ₹" + item.getPrice());
        }
        System.out.println("...........");
        System.out.println("Total Price : ₹"+user.getCart().totalPrice());
        System.out.println("-------------------------------------------------------");
    }
}
