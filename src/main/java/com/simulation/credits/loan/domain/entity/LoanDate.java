package com.simulation.credits.loan.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class LoanDate {
    private BigDecimal value;
    private Integer month;
    private LocalDate dateOfBirth;
}
