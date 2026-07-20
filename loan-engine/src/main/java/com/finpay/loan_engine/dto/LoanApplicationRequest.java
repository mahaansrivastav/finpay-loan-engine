package com.finpay.loan_engine.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class LoanApplicationRequest {
    @NotBlank(message= "Applicant name is required")
    private String applicantName;
    
    @Min(value =21, message = "Age must be atleast 21")
    @Max(value =65, message = "Age must not exceed 65")
    private int age;

    @Positive(message = "Annunal income must be positive")
    private double annualIncome;

    @Positive(message = "Requested amount must be positive")
    private double requestedAmount;

    @Min(value = 300, message= "Credit score must be at least 300")
    @Max(value =900, message = "Credit score must not exceed 900")
    private int creditScore;

    
    @PositiveOrZero(message = "Existing emi cannot be negative")
    private double existingEmi;

    @PositiveOrZero(message = "Active loans cannot be negative")
    private int existingActiveLoans;

    @NotBlank(message = "Employement type is required")
    private String employmentType;

    @Min(value = 6, message = "Tenure can be atleast 6 months")
    @Max(value = 360, message = "Tenure cannot exceed 360 months")
    private int loanTenureMonths;

}