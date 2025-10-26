package com.ucucite.fundify;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Customer_service_activity extends AppCompatActivity {

    ImageView cs_backButton;
    TextView tv_fqa1;
    TextView tv_fqa2;
    TextView tv_fqa3;
    TextView tv_fqa4;
    TextView tv_fqa5;
    TextView tv_fqa6;
    TextView tv_fqa7;
    TextView tv_fqa8;
    TextView tv_fqa9;
    TextView tv_fqa10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_service);



        cs_backButton = findViewById(R.id.cs_backButton);
        cs_backButton.setOnClickListener(v -> finish());

        tv_fqa1 = findViewById(R.id.tv_fqa1);
        tv_fqa2 = findViewById(R.id.tv_fqa2);
        tv_fqa3 = findViewById(R.id.tv_fqa3);
        tv_fqa4 = findViewById(R.id.tv_fqa4);
        tv_fqa5 = findViewById(R.id.tv_fqa5);
        tv_fqa6 = findViewById(R.id.tv_fqa6);
        tv_fqa7 = findViewById(R.id.tv_fqa7);
        tv_fqa8 = findViewById(R.id.tv_fqa8);
        tv_fqa9 = findViewById(R.id.tv_fqa9);
        tv_fqa10 = findViewById(R.id.tv_fqa10);

        // Set click listeners using a reusable method
        tv_fqa1.setOnClickListener(v -> showCustomDialog(R.layout.fqa));
        tv_fqa2.setOnClickListener(v -> showCustomDialog(R.layout.fqa1));
        tv_fqa3.setOnClickListener(v -> showCustomDialog(R.layout.fqa2));
        tv_fqa4.setOnClickListener(v -> showCustomDialog(R.layout.fqa3));
        tv_fqa5.setOnClickListener(v -> showCustomDialog(R.layout.fqa4));
        tv_fqa6.setOnClickListener(v -> showCustomDialog(R.layout.fqa5));
        tv_fqa7.setOnClickListener(v -> showCustomDialog(R.layout.fqa6));
        tv_fqa8.setOnClickListener(v -> showCustomDialog(R.layout.fqa7));
        tv_fqa9.setOnClickListener(v -> showCustomDialog(R.layout.fqa8));
        tv_fqa10.setOnClickListener(v -> showCustomDialog(R.layout.fqa9));
    }

    private void showCustomDialog(int layoutRes) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(layoutRes);

        ImageView cancelButton = dialog.findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.BOTTOM);

    }
}
