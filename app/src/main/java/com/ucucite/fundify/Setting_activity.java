package com.ucucite.fundify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Setting_activity extends AppCompatActivity {

    Button btn_logOut;
    ImageButton back_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting); // Set the layout

        // Initialize back_button
        back_button = findViewById(R.id.back_button);
        back_button.setOnClickListener(v -> finish()); // Closes the activity

        // Initialize btn_logOut
        btn_logOut = findViewById(R.id.btn_logOut); // Add this line to initialize the button
        btn_logOut.setOnClickListener(v -> {
            // Clear SharedPreferences (or other session data)
            SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(Setting_activity.this, Login_activity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}