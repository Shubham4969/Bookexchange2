package com.example.bookexchange;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PersonalDetailsActivity extends AppCompatActivity {

    private EditText firstNameInput, lastNameInput, mobileInput, emailInput;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_details);

        firstNameInput = findViewById(R.id.etFirstName);
        lastNameInput = findViewById(R.id.etLastName);
        mobileInput = findViewById(R.id.etMobileNumber);
        emailInput = findViewById(R.id.etEmail);
        submitButton = findViewById(R.id.btnSubmit);

        // ✅ GET CURRENT USER ID
        SharedPreferences userPrefs = getSharedPreferences("user", MODE_PRIVATE);
        String userId = userPrefs.getString("userId", "default");

        // ✅ CREATE UNIQUE KEY FOR EACH USER
        SharedPreferences prefs = getSharedPreferences("user_details_" + userId, MODE_PRIVATE);

        // ✅ LOAD DATA (USER-WISE)
        firstNameInput.setText(prefs.getString("firstName", ""));
        lastNameInput.setText(prefs.getString("lastName", ""));
        mobileInput.setText(prefs.getString("mobile", ""));
        emailInput.setText(prefs.getString("email", ""));

        // ✅ SAVE DATA (USER-WISE)
        submitButton.setOnClickListener(v -> {

            String fName = firstNameInput.getText().toString().trim();
            String lName = lastNameInput.getText().toString().trim();
            String mobile = mobileInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();

            if (fName.isEmpty()) {
                Toast.makeText(this, "Please enter your First Name", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("firstName", fName);
            editor.putString("lastName", lName);
            editor.putString("mobile", mobile);
            editor.putString("email", email);
            editor.apply();

            Toast.makeText(this, "Details Saved Successfully!", Toast.LENGTH_SHORT).show();
        });
    }
}