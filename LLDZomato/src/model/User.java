package model;

public class User {
    private int id;
    private static int idCounter=0;
    private String name;
    private String address;
    private Cart cart;

    public User(String address, String name) {
        this.address = address;
        this.name = name;
        this.id = ++idCounter;
        this.cart = new Cart();
    }

    public int getId() {
        return id;
    }

    public Cart getCart() {
        return cart;
    }

    public String getAddress() {
        return address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
