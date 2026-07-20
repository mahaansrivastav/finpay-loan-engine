package com.finpay.loan_engine.rules;

import org.springframework.stereotype.Component;

import com.finpay.loan_engine.model.LoanApplication;

@Component
public class AgeRule implements Rule {
    public RuleResult evaluate(LoanApplication application){
        int age = application.getAge();
        if (age<21 || age > 65){
            return new RuleResult(false,
                "AGE_NOT_ELIGIBLE",
                "AGE" + age + "is outside eligible range of 21 to 65"
            );
        }
        return new RuleResult(true, null, "Age is eligible");
    }
    
}
