package com.finpay.loan_engine.rules;

import org.springframework.stereotype.Component;

import com.finpay.loan_engine.model.LoanApplication;

@Component
public class CreditRule implements Rule {

    @Override
    public RuleResult evaluate(LoanApplication application){
        if (application.getCreditScore() < 600){
            return new RuleResult(false,
                "LOW_CREDIT_SCORE",
                "Credit score " + application.getCreditScore() + "is below minimum 600");
        }
        return new RuleResult(true, null, "Credit score acceptable");
    }
}
