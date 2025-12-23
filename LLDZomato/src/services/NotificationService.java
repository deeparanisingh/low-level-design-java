package services;

import model.MenuItem;
import model.Order;

public class NotificationService {
    public static void notify(Order order){
        System.out.println("-------------------------------------------------------");
        System.out.println("Notification    : New "+ order.getType() + " order placed");
        System.out.println("-------------------------------------------------------");
        System.out.println("Order Id        : "+order.getOrderId());
        System.out.println("Customer Name   : "+order.getUser().getName());
        System.out.println("Restaurant Name : "+order.getRestaurant().getName());
        System.out.println("Ordered items   : ");
        for(MenuItem item : order.getItems()){
            System.out.println(item.getName() + " : " + item.getPrice());
        }
        System.out.println("Total Price     : ₹"+order.getUser().getCart().totalPrice());
        System.out.println("Scheduled for   : "+order.getSchedule());
        System.out.println("Payment done");
        System.out.println("-------------------------------------------------------");
    }
}
