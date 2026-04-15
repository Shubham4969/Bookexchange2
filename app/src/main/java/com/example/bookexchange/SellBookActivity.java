package com.example.bookexchange;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SellBookActivity extends AppCompatActivity {

    EditText bookName, bookPrice;
    Spinner bookCondition;
    Button sellButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ MUST be first
        setContentView(R.layout.activity_sell_book);

        // ✅ Initialize views
        bookName = findViewById(R.id.bookName);
        bookPrice = findViewById(R.id.bookPrice);
        bookCondition = findViewById(R.id.bookCondition);
        sellButton = findViewById(R.id.sellButton);

        // ✅ Spinner data
        String[] conditions = {"New", "Good", "Fair"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                conditions
        );

        bookCondition.setAdapter(adapter);

        // ✅ Button click
        sellButton.setOnClickListener(v -> {

            String name = bookName.getText().toString().trim();
            String price = bookPrice.getText().toString().trim();
            String condition = bookCondition.getSelectedItem().toString();

            // ✅ Validation
            if (name.isEmpty()) {
                Toast.makeText(this, "Enter book name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (price.isEmpty()) {
                Toast.makeText(this, "Enter price", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Success message (for now)
            Toast.makeText(this,
                    "Book Added:\n" +
                            "Name: " + name +
                            "\nPrice: ₹" + price +
                            "\nCondition: " + condition,
                    Toast.LENGTH_LONG).show();

            // ✅ Clear fields
            bookName.setText("");
            bookPrice.setText("");
            bookCondition.setSelection(0);
        });
    }
}