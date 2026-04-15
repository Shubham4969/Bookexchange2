package com.example.bookexchange;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText email;
    Button sendOtpBtn;

    public static String generatedOtp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        email = findViewById(R.id.email);
        sendOtpBtn = findViewById(R.id.sendOtpBtn);

        sendOtpBtn.setOnClickListener(v -> {

            String userEmail = email.getText().toString().trim();

            // ✅ Empty check
            if (userEmail.isEmpty()) {
                Toast.makeText(this, "Enter Email!", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Email format check
            if (!Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
                Toast.makeText(this, "Enter valid email!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔢 Generate OTP
            generatedOtp = String.valueOf(new Random().nextInt(9000) + 1000);

            // 📧 Send OTP
            sendOtpEmail(userEmail, generatedOtp);
        });
    }

    private void sendOtpEmail(String userEmail, String otp) {

        new Thread(() -> {
            try {
                URL url = new URL("https://api.emailjs.com/api/v1.0/email/send");

                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");

                // ✅ IMPORTANT HEADERS
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Accept", "application/json");

                conn.setDoOutput(true);
                conn.setDoInput(true);

                // ✅ YOUR VALUES
                String serviceId = "service_urctydw";
                String templateId = "template_hqkxpe5";
                String publicKey = "hCA7Rqt7A7SdGpzqZ";

                // ✅ JSON BODY
                String jsonInput = "{"
                        + "\"service_id\":\"" + serviceId + "\","
                        + "\"template_id\":\"" + templateId + "\","
                        + "\"user_id\":\"" + publicKey + "\"," // 👈 Change "public_key" to "user_id" here
                        + "\"template_params\":{"
                        + "\"user_email\":\"" + userEmail + "\","
                        + "\"otp\":\"" + otp + "\""
                        + "}"
                        + "}";

                Log.d("JSON_DEBUG", jsonInput); // 🔍 debug

                // ✅ SEND REQUEST
                OutputStream os = conn.getOutputStream();
                byte[] input = jsonInput.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
                os.flush();
                os.close();

                int responseCode = conn.getResponseCode();

                InputStream is = (responseCode >= 200 && responseCode < 300)
                        ? conn.getInputStream()
                        : conn.getErrorStream();

                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line.trim());
                }
                reader.close();

                String finalResponse = response.toString();

                Log.d("EMAIL_RESPONSE", "Code: " + responseCode);
                Log.d("EMAIL_RESPONSE", "Body: " + finalResponse);

                runOnUiThread(() -> {
                    if (responseCode == 200) {

                        Toast.makeText(this, "OTP sent successfully 📩", Toast.LENGTH_LONG).show();

                        Intent intent = new Intent(this, VerifyOtpActivity.class);
                        intent.putExtra("email", userEmail);
                        startActivity(intent);

                    } else {

                        Toast.makeText(this,
                                "Error: " + finalResponse,
                                Toast.LENGTH_LONG).show();

                        Log.e("EMAIL_ERROR", finalResponse);
                    }
                });

            } catch (Exception e) {

                Log.e("EMAIL_EXCEPTION", e.toString());

                runOnUiThread(() ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
            }
        }).start();
    }
}