package com.ucucite.fundify;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ucucite.fundify.R;

import java.util.List;

public class LoanHistoryAdapter extends RecyclerView.Adapter<LoanHistoryAdapter.LoanHistoryViewHolder> {

    private List<LoanHistoryItem> loanHistoryItems;

    public LoanHistoryAdapter(List<LoanHistoryItem> loanHistoryItems) {
        this.loanHistoryItems = loanHistoryItems;
    }

    @NonNull
    @Override
    public LoanHistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_loan_history_adapter, parent, false);
        return new LoanHistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LoanHistoryViewHolder holder, int position) {
        LoanHistoryItem item = loanHistoryItems.get(position);
        holder.tvLoanAmount.setText(String.valueOf(item.getLoanAmount()));
        holder.tvRepaymentAmount.setText(String.format("%.2f", item.getRepaymentAmount()));
        holder.tvLoanDate.setText(item.getLoanDate());
        holder.tvDueDate.setText(item.getDueDate());
    }

    @Override
    public int getItemCount() {
        return loanHistoryItems.size();
    }

    static class LoanHistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvLoanAmount, tvRepaymentAmount, tvLoanDate, tvDueDate;

        public LoanHistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLoanAmount = itemView.findViewById(R.id.tv_loan_amount);
            tvRepaymentAmount = itemView.findViewById(R.id.tv_repayment_amount);
            tvLoanDate = itemView.findViewById(R.id.tv_loan_date);
            tvDueDate = itemView.findViewById(R.id.tv_due_date);
        }
    }
}