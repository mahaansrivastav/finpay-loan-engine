package com.finpay.loan_engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finpay.loan_engine.model.LoanDecision;

@Repository
public interface LoanDecisionRepository  extends JpaRepository<LoanDecision, Long>{

    
}
