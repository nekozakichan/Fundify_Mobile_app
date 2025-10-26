package com.ucucite.fundify;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Help_center_activity extends AppCompatActivity {

    ImageButton help_center_backButton;



    LinearLayout layout_email_services;
    LinearLayout layout_phone_services;
    LinearLayout layout_online_services;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_help_center);


        layout_online_services = findViewById(R.id.layout_online_services);
        layout_online_services.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Help_center_activity.this, Customer_service_activity.class);
                startActivity(intent);


            }
        });

        help_center_backButton = findViewById(R.id.help_center_backButton);
        help_center_backButton.setOnClickListener(v -> finish());

        layout_email_services = findViewById(R.id.layout_email_services);
        layout_email_services.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showDialog();

            }
        });
        layout_phone_services = findViewById(R.id.layout_phone_services);
        layout_phone_services.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showDialog1();

            }
        });
    }

    private void showDialog() {

        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.hc_bottomsheet);

        LinearLayout email1Layout = dialog.findViewById(R.id.layout_email1);
        LinearLayout email2Layout = dialog.findViewById(R.id.layout_email2);


        email1Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                Toast.makeText(Help_center_activity.this, "Copy success", Toast.LENGTH_SHORT).show();

            }
        });

        email2Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                Toast.makeText(Help_center_activity.this, "Copy success", Toast.LENGTH_SHORT).show();

            }
        });

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.BOTTOM);


    }
    private void showDialog1() {

        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.hc_bottomsheet_phone);

        LinearLayout phone1Layout = dialog.findViewById(R.id.layout_phone1);
        LinearLayout phone2Layout = dialog.findViewById(R.id.layout_phone2);
        LinearLayout phone3Layout = dialog.findViewById(R.id.layout_phone3);


        phone1Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                Toast.makeText(Help_center_activity.this, "Copy success", Toast.LENGTH_SHORT).show();

            }
        });

        phone2Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                Toast.makeText(Help_center_activity.this, "Copy success", Toast.LENGTH_SHORT).show();

            }
        });

        phone3Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.dismiss();
                Toast.makeText(Help_center_activity.this, "Copy success", Toast.LENGTH_SHORT).show();

            }
        });

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.BOTTOM);


    }
}