package com.finpay.loan_engine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finpay.loan_engine.dto.LoanApplicationRequest;
import com.finpay.loan_engine.dto.LoanApplicationResponse;
import com.finpay.loan_engine.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    
    @Autowired
    private LoanService loanservice;

    @PostMapping("/apply")
    public ResponseEntity<LoanApplicationResponse> apply(
        @Valid @RequestBody LoanApplicationRequest request){
            LoanApplicationResponse response = loanservice.apply(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
}