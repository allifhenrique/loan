package com.simulation.credits.loan.domain;

import com.simulation.credits.loan.domain.entity.LoanDate;
import com.simulation.credits.loan.domain.util.GenericCalculation;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Component
public class CalculationLoanPmt implements CalculationLoanStrategy{

    @Override
    public BigDecimal calculation(LoanDate loanDate) {
        BigDecimal pv = loanDate.getValue();
        BigDecimal r = GenericCalculation.obterTaxaPorIdade(GenericCalculation.calcularIdade(loanDate.getDateOfBirth()));
        int n = loanDate.getMonth();

        BigDecimal numerator = pv.multiply(r);
        BigDecimal denominator = BigDecimal.ONE.subtract(
                BigDecimal.ONE.add(r).pow(-n, new MathContext(10, RoundingMode.HALF_UP))
        );

        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }


}
