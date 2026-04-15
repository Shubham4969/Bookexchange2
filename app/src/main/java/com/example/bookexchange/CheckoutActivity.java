package com.example.bookexchange;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    EditText address, phone;
    Spinner paymentType;
    LinearLayout upiLayout, cardLayout;

    EditText upiId, upiPin;
    EditText cardNumber, cvv;

    Button placeOrderBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // ADDRESS + PHONE
        address = findViewById(R.id.address);
        phone = findViewById(R.id.phone);

        // PAYMENT
        paymentType = findViewById(R.id.paymentType);
        upiLayout = findViewById(R.id.upiLayout);
        cardLayout = findViewById(R.id.cardLayout);

        upiId = findViewById(R.id.upiId);
        upiPin = findViewById(R.id.upiPin);

        cardNumber = findViewById(R.id.cardNumber);
        cvv = findViewById(R.id.cvv);

        placeOrderBtn = findViewById(R.id.placeOrderBtn);

        // PAYMENT OPTIONS
        String[] options = {"Select Payment", "UPI", "Card", "Cash on Delivery"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                options
        );
        paymentType.setAdapter(adapter);

        // SHOW/HIDE PAYMENT FIELDS
        paymentType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                upiLayout.setVisibility(View.GONE);
                cardLayout.setVisibility(View.GONE);

                if (position == 1) { // UPI
                    upiLayout.setVisibility(View.VISIBLE);
                } else if (position == 2) { // CARD
                    cardLayout.setVisibility(View.VISIBLE);
                }
                // COD → nothing visible
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // PLACE ORDER BUTTON
        placeOrderBtn.setOnClickListener(v -> {

            String addr = address.getText().toString().trim();
            String ph = phone.getText().toString().trim();
            String selected = paymentType.getSelectedItem().toString();

            // BASIC VALIDATION
            if (addr.isEmpty() || ph.isEmpty()) {
                Toast.makeText(this, "Enter address & phone!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selected.equals("Select Payment")) {
                Toast.makeText(this, "Select payment method!", Toast.LENGTH_SHORT).show();
                return;
            }

            // UPI
            if (selected.equals("UPI")) {

                if (upiId.getText().toString().isEmpty() ||
                        upiPin.getText().toString().isEmpty()) {

                    Toast.makeText(this, "Enter UPI details!", Toast.LENGTH_SHORT).show();

                } else {
                    successOrder("UPI payment successful 💸 Your order is on the way!");
                }

            }
            // CARD
            else if (selected.equals("Card")) {

                if (cardNumber.getText().toString().isEmpty() ||
                        cvv.getText().toString().isEmpty()) {

                    Toast.makeText(this, "Enter card details!", Toast.LENGTH_SHORT).show();

                } else {
                    successOrder("Payment successful💳 Your order is on the way!");
                }

            }
            // COD
            else if (selected.equals("Cash on Delivery")) {

                successOrder("Order Placed (COD) 📦");

            }
        });
    }

    // ✅ SUCCESS METHOD
    private void successOrder(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        CartManager.clearCart(); // clear cart

        finish(); // go back
    }
}