package manager;

import model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
   private List<Order> orders = null;
   private static OrderManager instance=null;

   private OrderManager(){}

   public static OrderManager getInstance(){
       if(instance==null)
           instance = new OrderManager();
       return instance;
   }

   public void addOrder(Order order){
       if(orders==null)
           orders = new ArrayList<>();
       orders.add(order);
   }

   public void listOrders(){
       System.out.println("------------All Orders--------------");
       for(Order order:orders){
           System.out.println(order.getType()+" order for user : "+order.getUser().getName());
           System.out.println("order total amount : "+ order.getUser().getCart().totalPrice());
           System.out.println("order schedule for : "+ order.getSchedule());
       }
       System.out.println("-------------------------------------");
   }

}
