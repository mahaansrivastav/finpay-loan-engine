package com.finpay.loan_engine.rules;

import com.finpay.loan_engine.model.LoanApplication;

public interface Rule {
    RuleResult evaluate(LoanApplication application);
}