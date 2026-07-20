package com.finpay.loan_engine.rules;

import com.finpay.loan_engine.model.LoanApplication;

public class IncomeRule implements Rule {
    public RuleResult evaluate(LoanApplication application){
        double monthlyIncome = application.getAnnualIncome()/12;
        double proposedEmi = application.getRequestedAmount()/application.getLoanTenureMonths();
        double foir = (application.getExistingEmi() + proposedEmi)/monthlyIncome;

        if(foir > 0.50){
            return new RuleResult(false,
                "HIGH_FOIR",
                "FOIR is " + String.format("%.Of", foir*100) + "%, exceeds 50%");
        }
        return new RuleResult(true, null, "FOIR within acceptable range");
    }
}
