package com.example.bookexchange;

import android.os.Bundle;
import android.widget.*;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;

public class SellActivity extends AppCompatActivity {

    EditText bookName, bookPrice;
    Spinner conditionSpinner;
    Button sellBtn;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sell);

        bookName = findViewById(R.id.bookName);
        bookPrice = findViewById(R.id.bookPrice);
        conditionSpinner = findViewById(R.id.conditionSpinner);
        sellBtn = findViewById(R.id.sellBtn);

        dbHelper = new DBHelper(this);

        // Spinner data
        String[] conditions = {"New", "Good", "Fair"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                conditions
        );
        conditionSpinner.setAdapter(adapter);

        sellBtn.setOnClickListener(v -> {

            String name = bookName.getText().toString().trim();
            String price = bookPrice.getText().toString().trim();
            String condition = conditionSpinner.getSelectedItem().toString();

            // Validation
            if (name.isEmpty() || price.isEmpty()) {
                Toast.makeText(this, "Enter all fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ DEFAULT IMAGE (you can improve later)
            int image = R.drawable.book1;

            // ✅ GET USER ID
            SharedPreferences prefs = getSharedPreferences("user", MODE_PRIVATE);
            String userId = prefs.getString("userId", "default");

            // ✅ CREATE BOOK (FIXED)
            Book book = new Book(name, price, condition, image, userId);

            // ✅ SAVE TO DATABASE (VERY IMPORTANT)
            dbHelper.insertBook(book);

            Toast.makeText(this, "Book Added!", Toast.LENGTH_SHORT).show();

            finish(); // back to HomeActivity
        });
    }
}