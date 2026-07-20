package com.finpay.loan_engine.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finpay.loan_engine.dto.LoanApplicationRequest;
import com.finpay.loan_engine.dto.LoanApplicationResponse;
import com.finpay.loan_engine.engine.RuleEngine;
import com.finpay.loan_engine.model.LoanApplication;
import com.finpay.loan_engine.model.LoanDecision;
import com.finpay.loan_engine.repository.LoanApplicationRepository;
import com.finpay.loan_engine.repository.LoanDecisionRepository;
import com.finpay.loan_engine.rules.RuleResult;

@Service
public class LoanService {
    
    @Autowired
    private LoanApplicationRepository applicationRepository;

    @Autowired
    private LoanDecisionRepository decisionRepository;

    @Autowired
    private RuleEngine ruleEngine;

    public LoanApplicationResponse apply(LoanApplicationRequest request){

        //Step 1: Map request to entity and save
        LoanApplication application = new LoanApplication();
        application.setApplicantName(request.getApplicantName());
        application.setAge(request.getAge());
        application.setAnnualIncome(request.getAnnualIncome());
        application.setRequestedAmount(request.getRequestedAmount());
        application.setCreditScore(request.getCreditScore());
        application.setExistingActiveLoans(request.getExistingActiveLoans());
        application.setExistingEmi(request.getExistingEmi());
        application.setEmploymentType(request.getEmploymentType());
        application.setLoanTenureMonths(request.getLoanTenureMonths());
        application = applicationRepository.save(application);

        //Step 2: Run all rules.
        List<RuleResult> results = ruleEngine.evaluate(application);

        //Step 3: Collect failedreason code
        List<String> failures = results.stream().filter(r-> !r.isPassed()).map(RuleResult::getReasonCode).collect(Collectors.toList());

        //Step 4: Determine decision
        String decision = failures.isEmpty() ? "APPROVED" : "REJECTED";

        //Step 5: Calculate interestrate only if approved
        Double interestRate = null;
        Double approvedAmount = null;
        if(decision.equals("APPROVED")){
            approvedAmount = request.getRequestedAmount();
            if(request.getCreditScore() >= 750) interestRate = 8.5;
            else if(request.getCreditScore() >=700) interestRate = 10.0;
            else interestRate = 12.0; 
        }
        //Step 6: Update application status.
        application.setStatus(decision);
        applicationRepository.save(application);

        //Step 7: Save Decision
        LoanDecision  loanDecision = new LoanDecision();
        loanDecision.setApplication(application);
        loanDecision.setDecision(decision);
        loanDecision.setReasonCodes(String.join(",", failures));
        loanDecision.setApprovedAmount(approvedAmount);
        loanDecision.setInterestRate(interestRate);
        decisionRepository.save(loanDecision);

        //Step 8: Build and return response
        String message = decision.equals("APPROVED")
        ? "Congratulations! Your loan is approved."
        :"Sorry, your application was rejected.";

        return LoanApplicationResponse.builder()
        .applicationId(application.getId())
        .applicationName(application.getApplicantName())
        .decision(decision)
        .reasonCodes(failures)
        .approvedAmount(approvedAmount)
        .interestRate(interestRate)
        .message(message)
        .decideAt(application.getAppliedAt())
        .build();
    }

}
