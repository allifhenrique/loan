package com.simulation.credits.loan.domain;

import com.simulation.credits.loan.domain.entity.LoanDate;

import java.math.BigDecimal;

public interface CalculationLoanStrategy {
    BigDecimal calculation(LoanDate loanDate);
}
