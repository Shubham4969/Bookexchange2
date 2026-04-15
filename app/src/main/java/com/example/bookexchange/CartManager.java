package com.example.bookexchange;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    public static List<Book> cartList = new ArrayList<>();

    public static void addToCart(Book book) {
        cartList.add(book);
    }

    public static List<Book> getCartItems() {
        return cartList;
    }

    public static void clearCart() {
        cartList.clear();
    }
}