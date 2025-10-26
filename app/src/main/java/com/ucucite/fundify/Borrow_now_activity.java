package com.ucucite.fundify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class Borrow_now_activity extends AppCompatActivity {

    ImageButton btnBack;
    private SeekBar seekBarLoanAmount;
    private TextView tvLoanAmountLabel, tvLoanAmountReceived, tvMonthlyRepayment, tvDueDate, tvRepaymentDuration, tvWithdrawalMethod;

    private Button btnGetCash;
    private int loanAmount = 0;
    private int repaymentMonths = 1; // Default to 1 month
    private static final double INTEREST_RATE = 0.05; // 5% interest rate

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_borrow_now);

        // Initialize views
        seekBarLoanAmount = findViewById(R.id.seekBarLoanAmount);
        tvLoanAmountLabel = findViewById(R.id.tvLoanAmountLabel);
        tvLoanAmountReceived = findViewById(R.id.tvLoanAmountReceived);
        tvMonthlyRepayment = findViewById(R.id.tvMonthlyRepayment);
        tvDueDate = findViewById(R.id.tvDueDate);
        tvRepaymentDuration = findViewById(R.id.tvRepaymentDuration);
        tvWithdrawalMethod = findViewById(R.id.tvWithdrawalMethod);
        btnGetCash = findViewById(R.id.btnGetCash);
        btnBack = findViewById(R.id.btnBack);

        // Set up SeekBar for loan amount
        seekBarLoanAmount.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                loanAmount = progress;
                updateLoanDetails();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        tvRepaymentDuration.setOnClickListener(v -> showRepaymentDurationDialog());
        tvWithdrawalMethod.setOnClickListener(v -> showWithdrawalMethodDialog());
        btnBack.setOnClickListener(v -> finish());
        btnGetCash.setOnClickListener(v -> submitLoanApplication());

        updateLoanDetails();
    }

    private void updateLoanDetails() {
        tvLoanAmountLabel.setText("Loan Amount: " + loanAmount);
        tvLoanAmountReceived.setText("Loan Amount Received: " + loanAmount);

        double totalRepayment = loanAmount * (1 + INTEREST_RATE);
        double monthlyRepayment = repaymentMonths > 0 ? totalRepayment / repaymentMonths : totalRepayment;
        tvMonthlyRepayment.setText("Monthly Repayment Amount: " + String.format("%.2f", monthlyRepayment));

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MONTH, repaymentMonths);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
        tvDueDate.setText("Due Date: " + dateFormat.format(calendar.getTime()));
    }

    private void showRepaymentDurationDialog() {
        String[] durations = {"1 Month", "2 Months", "3 Months", "6 Months", "12 Months"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Repayment Duration");
        builder.setItems(durations, (dialog, which) -> {
            tvRepaymentDuration.setText(durations[which]);
            repaymentMonths = Integer.parseInt(durations[which].split(" ")[0]);
            updateLoanDetails();
        });
        builder.show();
    }

    private void showWithdrawalMethodDialog() {
        String[] methods = {"Bank Transfer", "PayPal", "Gcash", "PayMaya"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Withdrawal Method");
        builder.setItems(methods, (dialog, which) -> {
            tvWithdrawalMethod.setText(methods[which]);
        });
        builder.show();
    }

    private void submitLoanApplication() {
        if (tvWithdrawalMethod.getText().toString().equals("Select Withdrawal Method")) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage("Please select a withdrawal method.");
            builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
            builder.show();
            return;
        }

        // Save loan details to SharedPreferences
        SharedPreferences preferences = getSharedPreferences("LoanData", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("loan_amount", loanAmount);

        double totalRepayment = loanAmount * (1 + INTEREST_RATE);
        double monthlyRepayment = repaymentMonths > 0 ? totalRepayment / repaymentMonths : totalRepayment;
        editor.putFloat("monthly_repayment", (float) monthlyRepayment);

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MONTH, repaymentMonths);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
        String dueDate = dateFormat.format(calendar.getTime());
        editor.putString("due_date", dueDate);

        editor.putString("loan_date", "2022/11/03"); // Hardcoded for now, as in the image
        editor.putInt("installment_current", 1);
        editor.putInt("installment_total", 1);
        editor.apply();

        Intent resultIntent = new Intent();
        resultIntent.putExtra("loan_amount", loanAmount);
        setResult(RESULT_OK, resultIntent);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Loan application submitted successfully!\nAmount: " + loanAmount + "\nWithdrawal Method: " + tvWithdrawalMethod.getText());
        builder.setPositiveButton("OK", (dialog, which) -> {
            dialog.dismiss();
            finish();
        });
        builder.show();
    }
}
