package com.example.bookexchange;

import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    ListView cartListView;
    Button buyNowBtn;
    TextView subTotal, tax, total;
    Spinner paymentSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartListView = findViewById(R.id.cartList);
        buyNowBtn = findViewById(R.id.buyNowBtn);
        subTotal = findViewById(R.id.subTotal);
        tax = findViewById(R.id.tax);
        total = findViewById(R.id.total);
        paymentSpinner = findViewById(R.id.paymentSpinner);

        List<Book> cartItems = CartManager.getCartItems();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1
        );

        double subtotalValue = 0;

        for (Book book : cartItems) {

            adapter.add(book.getTitle() + " - " + book.getPrice());

            // REMOVE ₹ SYMBOL AND CONVERT
            String priceStr = book.getPrice().replace("₹", "");
            subtotalValue += Double.parseDouble(priceStr);
        }

        cartListView.setAdapter(adapter);

        // ✅ TAX CALCULATION (5%)
        double taxValue = subtotalValue * 0.05;

        // ✅ TOTAL
        double totalValue = subtotalValue + taxValue;

        subTotal.setText("Subtotal: ₹" + subtotalValue);
        tax.setText("Tax (5%): ₹" + taxValue);
        total.setText("Total: ₹" + totalValue);

        // ✅ PAYMENT OPTIONS
        String[] payments = {"Cash on Delivery", "UPI", "Credit Card"};
        ArrayAdapter<String> payAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                payments
        );
        paymentSpinner.setAdapter(payAdapter);

        // BUY NOW
        buyNowBtn.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
            startActivity(intent);
        });
    }
}