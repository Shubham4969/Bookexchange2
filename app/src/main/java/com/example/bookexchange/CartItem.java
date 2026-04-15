package com.example.bookexchange;

public class CartItem {

    String name, price;

    public CartItem(String name, String price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
}