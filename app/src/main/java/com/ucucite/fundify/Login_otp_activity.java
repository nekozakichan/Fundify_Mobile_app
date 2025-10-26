package com.ucucite.fundify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login_otp_activity extends AppCompatActivity {

    Button btn_login_signup;
    EditText ed_login_phoneInput;
    TextView verification_otp_textview;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_otp);

        verification_otp_textview = findViewById(R.id.verification_otp_textview);
        btn_login_signup = findViewById(R.id.btn_otp_signup);

        // Get the phone number from Intent
        String phoneNumber = getIntent().getStringExtra("phone_number");

        // Display it
        if (phoneNumber != null) {
            verification_otp_textview.setText("Verification code sent to " + phoneNumber);
        }

        btn_login_signup = findViewById(R.id.btn_otp_signup);

        btn_login_signup.setOnClickListener((v) -> {

            Intent intent = new Intent(Login_otp_activity.this, MainActivity.class);
            startActivity(intent);
        });

    }
}