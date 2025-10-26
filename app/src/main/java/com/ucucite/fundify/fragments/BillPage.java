package com.ucucite.fundify.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;
import com.ucucite.fundify.Borrow_now_activity;
import com.ucucite.fundify.LoanHistoryAdapter;
import com.ucucite.fundify.LoanHistoryItem;
import com.ucucite.fundify.MainActivity;
import com.ucucite.fundify.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BillPage extends Fragment {

    private View view;
    private TabLayout tabLayout;
    private FrameLayout tabContent;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_bill_page, container, false);

        tabLayout = view.findViewById(R.id.tabLayout);
        tabContent = view.findViewById(R.id.tabContent);

        showCurrent();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) {
                    showCurrent();
                } else if (position == 1) {
                    showHistory();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        return view;
    }

    private void showCurrent() {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View currentView = inflater.inflate(R.layout.current_loan_layout, tabContent, false);

        // Retrieve loan data from SharedPreferences
        SharedPreferences preferences = requireContext().getSharedPreferences("LoanData", 0);
        int loanAmount = preferences.getInt("loan_amount", 0);
        float monthlyRepayment = preferences.getFloat("monthly_repayment", 0);
        String dueDate = preferences.getString("due_date", "N/A");
        String loanDate = preferences.getString("loan_date", "N/A");
        int installmentCurrent = preferences.getInt("installment_current", 1);
        int installmentTotal = preferences.getInt("installment_total", 1);

        // Find the layouts
        LinearLayout noLoanLayout = currentView.findViewById(R.id.no_loan_layout);
        LinearLayout activeLoanLayout = currentView.findViewById(R.id.active_loan_layout);

        if (loanAmount > 0) {
            // Show active loan layout
            noLoanLayout.setVisibility(View.GONE);
            activeLoanLayout.setVisibility(View.VISIBLE);

            // Update UI with loan data
            TextView tvRepaymentDate = currentView.findViewById(R.id.tv_repayment_date);
            TextView tvRepaymentAmount = currentView.findViewById(R.id.tv_repayment_amount);
            TextView tvMyLoan = currentView.findViewById(R.id.tv_my_loan);
            TextView tvInstallment = currentView.findViewById(R.id.tv_installment);

            tvRepaymentDate.setText(dueDate);
            tvRepaymentAmount.setText(String.format("%.2f", monthlyRepayment));
            tvMyLoan.setText(loanAmount + " (" + loanDate + ")");
            tvInstallment.setText(installmentCurrent + "/" + installmentTotal);

            // Set up Repay button
            Button btnRepay = currentView.findViewById(R.id.btn_repay);
            btnRepay.setOnClickListener(v -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
                builder.setMessage("Repay ₱" + String.format("%.2f", monthlyRepayment) + " now?");
                builder.setPositiveButton("Confirm", (dialog, which) -> {
                    // Move loan to history
                    SharedPreferences historyPrefs = requireContext().getSharedPreferences("LoanHistory", 0);
                    SharedPreferences.Editor historyEditor = historyPrefs.edit();
                    String historyKey = "loan_" + System.currentTimeMillis();
                    historyEditor.putInt(historyKey + "_amount", loanAmount);
                    historyEditor.putFloat(historyKey + "_repayment", monthlyRepayment);
                    historyEditor.putString(historyKey + "_due_date", dueDate);
                    historyEditor.putString(historyKey + "_loan_date", loanDate);
                    historyEditor.apply();

                    // Clear current loan data
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.clear();
                    editor.apply();

                    // Refresh the UI
                    showCurrent();

                    AlertDialog.Builder successBuilder = new AlertDialog.Builder(requireContext());
                    successBuilder.setMessage("Repayment successful!");
                    successBuilder.setPositiveButton("OK", (dialog2, which2) -> dialog2.dismiss());
                    successBuilder.show();
                });
                builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
                builder.show();
            });
        } else {
            // Show no loan layout
            noLoanLayout.setVisibility(View.VISIBLE);
            activeLoanLayout.setVisibility(View.GONE);

            // Set up Borrow Now button
            Button borrowNowBtn = currentView.findViewById(R.id.borrowNowBtn);
            borrowNowBtn.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), MainActivity.class);
                startActivity(intent);
            });
        }

        tabContent.removeAllViews();
        tabContent.addView(currentView);
    }

    private void showHistory() {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View historyView = inflater.inflate(R.layout.history_loan_layout, tabContent, false);

        // Find the layouts
        LinearLayout noHistoryLayout = historyView.findViewById(R.id.no_history_layout);
        RecyclerView rvLoanHistory = historyView.findViewById(R.id.rv_loan_history);

        // Retrieve loan history from SharedPreferences
        SharedPreferences historyPrefs = requireContext().getSharedPreferences("LoanHistory", 0);
        Map<String, ?> allEntries = historyPrefs.getAll();
        List<LoanHistoryItem> loanHistoryItems = new ArrayList<>();

        // Iterate through all entries to find loan records
        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("_amount")) {
                String baseKey = key.substring(0, key.length() - "_amount".length());
                int loanAmount = historyPrefs.getInt(baseKey + "_amount", 0);
                float repaymentAmount = historyPrefs.getFloat(baseKey + "_repayment", 0);
                String loanDate = historyPrefs.getString(baseKey + "_loan_date", "N/A");
                String dueDate = historyPrefs.getString(baseKey + "_due_date", "N/A");
                loanHistoryItems.add(new LoanHistoryItem(loanAmount, repaymentAmount, loanDate, dueDate));
            }
        }

        // Toggle visibility based on history
        if (loanHistoryItems.isEmpty()) {
            noHistoryLayout.setVisibility(View.VISIBLE);
            rvLoanHistory.setVisibility(View.GONE);
        } else {
            noHistoryLayout.setVisibility(View.GONE);
            rvLoanHistory.setVisibility(View.VISIBLE);

            // Set up RecyclerView
            rvLoanHistory.setLayoutManager(new LinearLayoutManager(getContext()));
            LoanHistoryAdapter adapter = new LoanHistoryAdapter(loanHistoryItems);
            rvLoanHistory.setAdapter(adapter);
        }

        tabContent.removeAllViews();
        tabContent.addView(historyView);
    }
}