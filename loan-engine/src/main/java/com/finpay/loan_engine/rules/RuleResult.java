package com.finpay.loan_engine.rules;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RuleResult {
    private boolean passed;
    private String reasonCode;
    private String description;
}
