package com.example.bookexchange;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    Button btnDetails, btnSettings, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize buttons
        btnDetails = findViewById(R.id.btnDetails);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        // ✅ FIXED: OPEN PersonalDetailsActivity
        btnDetails.setOnClickListener(v -> {
            Toast.makeText(ProfileActivity.this, "Personal Details Clicked", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ProfileActivity.this, PersonalDetailsActivity.class);
            startActivity(intent);
        });

        btnSettings.setOnClickListener(v ->
                Toast.makeText(ProfileActivity.this, "Settings Page", Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(ProfileActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}