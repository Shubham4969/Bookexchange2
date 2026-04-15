package com.example.bookexchange;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.LinearLayout;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class SignupActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etBirth, etPassword;
    Button btnCreate;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etBirth = findViewById(R.id.etBirth);
        etPassword = findViewById(R.id.etPassword);
        btnCreate = findViewById(R.id.btnCreateAccount);

        mAuth = FirebaseAuth.getInstance();

        btnCreate.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String birth = etBirth.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // VALIDATION
            if (TextUtils.isEmpty(name)) {
                etName.setError("Enter your name");
                return;
            }

            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Enter your email");
                return;
            }

            if (TextUtils.isEmpty(phone)) {
                etPhone.setError("Enter phone number");
                return;
            }

            if (TextUtils.isEmpty(birth)) {
                etBirth.setError("Enter birthdate");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                etPassword.setError("Enter password");
                return;
            }

            if (password.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                return;
            }

            // FIREBASE SIGNUP
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            Toast.makeText(SignupActivity.this,
                                    "Signup Successful",
                                    Toast.LENGTH_SHORT).show();

                            finish(); // go back to login

                        } else {

                            Toast.makeText(SignupActivity.this,
                                    "Error: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();

                            Intent intent = new Intent(SignupActivity.this, HomeActivity.class);
                            startActivity(intent);
                            finish();
                        }

                    });

        });
    }
}