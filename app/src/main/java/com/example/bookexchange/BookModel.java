package com.example.bookexchange;

public class BookModel {

    String name, price, condition;

    public BookModel(String name, String price, String condition) {
        this.name = name;
        this.price = price;
        this.condition = condition;
    }

    public String getName() { return name; }
    public String getPrice() { return price; }
    public String getCondition() { return condition; }
}