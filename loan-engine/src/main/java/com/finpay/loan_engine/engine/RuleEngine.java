package com.finpay.loan_engine.engine;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finpay.loan_engine.model.LoanApplication;
import com.finpay.loan_engine.rules.Rule;
import com.finpay.loan_engine.rules.RuleResult;

@Component
public class RuleEngine {
    @Autowired
    private List<Rule> rules;

    public  List<RuleResult> evaluate(LoanApplication application){
        
        return rules.stream().map(rule -> rule.evaluate(application))
        .collect(Collectors.toList());
    }

}
