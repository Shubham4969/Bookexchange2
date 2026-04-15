package com.example.bookexchange;

public class Book {

    private String title;
    private String price;
    private String condition;
    private int image;
    private String userId; // ✅ who added the book

    // 🔹 Constructor
    public Book(String title, String price, String condition, int image, String userId) {
        this.title = title;
        this.price = price;
        this.condition = condition;
        this.image = image;
        this.userId = userId;
    }

    // 🔹 Getters
    public String getTitle() {
        return title;
    }

    public String getPrice() {
        return price;
    }

    public String getCondition() {
        return condition;
    }

    public int getImage() {
        return image;
    }

    public String getUserId() {
        return userId;
    }

    // 🔹 Setters (optional but useful)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}