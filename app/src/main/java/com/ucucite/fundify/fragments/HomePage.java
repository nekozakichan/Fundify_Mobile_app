package com.ucucite.fundify.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ucucite.fundify.Borrow_now_activity;
import com.ucucite.fundify.Help_center_activity;
import com.ucucite.fundify.R;

public class HomePage extends Fragment {

    private static final int REQUEST_CODE_LOAN_APPLICATION = 1001;

    private View view;
    private Button howToLoanBtn, borrowNowBtn;
    private ImageButton helpCenterIcon;
    private TextView tvAmount; // Reference to the loan amount TextView

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home_page, container, false);

        // Initialize views
        borrowNowBtn = view.findViewById(R.id.borrowNowBtn);
        helpCenterIcon = view.findViewById(R.id.help_center_Icon);
        tvAmount = view.findViewById(R.id.tv_amount); // Loan amount TextView

        // Set default loan amount
        tvAmount.setText("₱0");

        // Borrow Now button click listener
        borrowNowBtn.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), Borrow_now_activity.class);
            startActivityForResult(intent, REQUEST_CODE_LOAN_APPLICATION);
        });

        // Help Center button click listener
        helpCenterIcon.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), Help_center_activity.class);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_LOAN_APPLICATION && resultCode == Activity.RESULT_OK && data != null) {
            // Retrieve the loan amount from the result
            int loanAmount = data.getIntExtra("loan_amount", 0);
            // Update the loan amount TextView
            tvAmount.setText("₱" + loanAmount);
        }
    }
}