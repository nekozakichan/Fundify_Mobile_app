package com.ucucite.fundify;

public class LoanHistoryItem {
    private int loanAmount;
    private float repaymentAmount;
    private String loanDate;
    private String dueDate;

    public LoanHistoryItem(int loanAmount, float repaymentAmount, String loanDate, String dueDate) {
        this.loanAmount = loanAmount;
        this.repaymentAmount = repaymentAmount;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public float getRepaymentAmount() {
        return repaymentAmount;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public String getDueDate() {
        return dueDate;
    }
}