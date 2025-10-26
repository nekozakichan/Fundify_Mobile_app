package com.ucucite.fundify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ucucite.fundify.fragments.MePage;

public class Repayment_record extends AppCompatActivity {


    Button rep_record_back_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_repayment_record);

        rep_record_back_btn = findViewById(R.id.rep_record_back_btn);
        rep_record_back_btn.setOnClickListener(v -> {
            finish();
        });

    }
}