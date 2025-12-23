package model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Restaurant restaurant;
    private List<MenuItem> items;

    public Cart() {
        this.restaurant = null;
    }

    public int totalPrice(){
        int total=0;
        if(items!=null){
            for(MenuItem item:items){
                total+=item.getPrice();
            }
        }
        return total;
    }
    public void addToCart(MenuItem item){
        if(restaurant==null){
            System.out.println("Please select the restaurant");
            return;
        }
        if(items==null)
            items=new ArrayList<>();
        items.add(item);
    }
    public boolean isEmpty(){
        if(items==null || restaurant==null)
            return true;
        return false;
    }
    public void clearCart(){
        items.clear();
        restaurant=null;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}
