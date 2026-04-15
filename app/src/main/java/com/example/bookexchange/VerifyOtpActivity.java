package com.example.bookexchange;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class VerifyOtpActivity extends AppCompatActivity {

    EditText otp, newPassword;
    Button resetBtn;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        otp = findViewById(R.id.otp);
        newPassword = findViewById(R.id.newPassword);
        resetBtn = findViewById(R.id.resetBtn);

        dbHelper = new DBHelper(this);

        String email = getIntent().getStringExtra("email");

        resetBtn.setOnClickListener(v -> {

            String enteredOtp = otp.getText().toString();
            String newPass = newPassword.getText().toString();

            if (!enteredOtp.equals(ForgotPasswordActivity.generatedOtp)) {
                Toast.makeText(this, "Invalid OTP ❌", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newPass.isEmpty()) {
                Toast.makeText(this, "Enter new password!", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ UPDATE PASSWORD
            boolean updated = dbHelper.updatePasswordByEmail(email, newPass);

            if (updated) {
                Toast.makeText(this, "Password Reset Successful ✅", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(this, "User not found ❌", Toast.LENGTH_SHORT).show();
            }
        });
    }
}