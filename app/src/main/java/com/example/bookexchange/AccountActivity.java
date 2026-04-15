package com.example.bookexchange;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AccountActivity extends AppCompatActivity {

    Button btnPersonal, btnSettings, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        btnPersonal = findViewById(R.id.btnPersonal);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        // ✅ FIXED HERE
        btnPersonal.setOnClickListener(v -> {
            Intent intent = new Intent(AccountActivity.this, PersonalDetailsActivity.class);
            startActivity(intent);
        });
    }
}