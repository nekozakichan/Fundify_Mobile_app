package com.ucucite.fundify.fragments;

import static android.content.Intent.getIntent;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ucucite.fundify.Help_center_activity;
import com.ucucite.fundify.Like_us;
import com.ucucite.fundify.Login_activity;
import com.ucucite.fundify.MyProfile_activity;
import com.ucucite.fundify.R;
import com.ucucite.fundify.Repayment_record;
import com.ucucite.fundify.Setting_activity;
import com.ucucite.fundify.Signup_activity;

public class MePage extends Fragment {

    View view;

    TextView profile;

    Button btn_repayment_button;
    Button btn_likeus_button;
    Button Hp_button;
    Button btn_setting_button;
    private TextView tvPhoneNumber; // To display the phone number


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        view = inflater.inflate(R.layout.fragment_me_page, container, false);

        tvPhoneNumber = view.findViewById(R.id.textView3); // The TextView for phone number
        // Retrieve phone number from SharedPreferences
        SharedPreferences preferences = requireContext().getSharedPreferences("UserData", 0);
        String phoneNumber = preferences.getString("phone_number", "N/A");
        tvPhoneNumber.setText(phoneNumber);

        btn_repayment_button = view.findViewById(R.id.btn_repayment_button);
        btn_repayment_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), Repayment_record.class);
                startActivity(intent);
            }
        });

        btn_likeus_button = view.findViewById(R.id.btn_likeus_button);
        btn_likeus_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), Like_us.class);
                startActivity(intent);
            }
        });

        profile = view.findViewById(R.id.tv_nav_me_profile);
        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), MyProfile_activity.class);
                startActivity(intent);
            }
        });

        Hp_button = view.findViewById(R.id.Hp_button);
        Hp_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), Help_center_activity.class);
                startActivity(intent);
            }
        });

        btn_setting_button = view.findViewById(R.id.btn_setting_button);
        btn_setting_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), Setting_activity.class);
                startActivity(intent);
            }
        });

        return view;
    }
}
