package com.ucucite.fundify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.hbb20.CountryCodePicker;
import com.ucucite.fundify.fragments.MePage;

public class Login_activity extends AppCompatActivity {

    CountryCodePicker countryCodePicker;
    EditText ed_login_phoneInput;
    Button btn_login_proceed;
    TextView createAccount;
    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);



        checkBox = findViewById(R.id.privacyCheckbox);
        countryCodePicker = findViewById(R.id.countryCodePicker);
        ed_login_phoneInput = findViewById(R.id.ed_login_phoneInput);
        btn_login_proceed = findViewById(R.id.btn_login_proceed);
        countryCodePicker.registerCarrierNumberEditText(ed_login_phoneInput);

        btn_login_proceed.setOnClickListener((v) -> {
            if (!checkBox.isChecked()) {
                Toast.makeText(Login_activity.this, "Please tick the box to accept the terms", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!countryCodePicker.isValidFullNumber()) {
                ed_login_phoneInput.setError("Phone number is not valid");
                return;
            }

            // ✅ Get the full phone number (including country code)
            String fullPhoneNumber = countryCodePicker.getFullNumberWithPlus();

            // Save the phone number to SharedPreferences
            SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("phone_number", fullPhoneNumber);
            editor.apply();

            Intent intent = new Intent(Login_activity.this, Login_otp_activity.class);
            intent.putExtra("phone_number", fullPhoneNumber);
            startActivity(intent);
        });
    }
}