package com.finpay.loan_engine.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;
import java.time.LocalDateTime;

@Data
@Builder
public class LoanApplicationResponse {
    private Long applicationId;
    private String applicationName;
    private String decision;            // APROVED / REJECTED
    private List<String> reasonCodes;   //  EMPTY IF APPROVED
    private Double approvedAmount;      //NULL IF REJECTED 
    private Double interestRate;        //NULL IF REJECTED
    private String message;
    private LocalDateTime decideAt;
}