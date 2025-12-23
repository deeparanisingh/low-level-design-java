package model;

import paymentStrategy.IPaymentStrategy;

import java.util.List;

public abstract class Order {
    private int orderId;
    private Restaurant restaurant;
    private User user;
    private IPaymentStrategy paymentStrategy;
    private List<MenuItem> items;
    private static int idCounter =0;
    private double total;
    private String schedule;
    public Order() {
        this.orderId = ++idCounter;
        this.restaurant = null;
        this.user = null;
        this.paymentStrategy = null;
        this.total=0.0;
        this.schedule="";
    }

    public boolean processPayment(){
        if(paymentStrategy!=null) {
            paymentStrategy.pay(total);
            return true;
        }
        else
            System.out.println("Please select payment strategy!!!");
        return false;
    }

    //implemented by child class
    public abstract String getType();

    public int getOrderId() {
        return orderId;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public IPaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
}
