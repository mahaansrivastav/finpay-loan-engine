# Loan Decision Engine

A simplified FICO Blaze-style rule engine for loan approvals, built with Spring Boot 3, 
Spring Data JPA, and H2. Demonstrates the Strategy design pattern — each business rule 
(credit score, income-to-obligation ratio, age eligibility) is an independent, pluggable 
component. Adding a new rule requires zero changes to existing code.

## Tech Stack
- Java 21, Spring Boot 3.5
- Spring Data JPA + H2 (in-memory)
- Lombok
- Maven

## Features
- REST API for loan application submission
- Independent rule evaluation (Strategy pattern)
- FOIR (Fixed Obligation to Income Ratio) calculation
- Interest rate tiering based on credit score
- Full audit trail — application + decision persisted separately
