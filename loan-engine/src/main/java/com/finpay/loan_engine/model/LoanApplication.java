package com.finpay.loan_engine.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "loan_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;
    private int age;
    private double annualIncome;
    private double requestedAmount;
    private int creditScore;
    private double existingEmi;
    private int existingActiveLoans;
    private String employmentType;      // SALARIED, SELF_EMPLOYED, UNEMPLOYED
    private int loanTenureMonths;

    private String status;              // PENDING, APPROVED, REJECTED
    private LocalDateTime appliedAt;
    
    @PrePersist
    public void prePersist(){
        this.appliedAt = LocalDateTime.now();
        this.status = "PENDING";
    }
}
