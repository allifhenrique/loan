package com.simulation.credits.loan.domain.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;

public class GenericCalculation {

    private GenericCalculation(){
        throw new IllegalStateException("Utility class");
    }

    public static int calcularIdade(LocalDate dataNascimento) {
        LocalDate hoje = LocalDate.now();
        return Period.between(dataNascimento, hoje).getYears();
    }

    public static BigDecimal obterTaxaPorIdade(int idade) {
        int taxa;
        if (idade <= 25) taxa = 5;
        else if (idade <= 40) taxa = 3;
        else if (idade <= 60) taxa = 2;
        else taxa = 4;

        return BigDecimal.valueOf(taxa).divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_UP);
    }
}
