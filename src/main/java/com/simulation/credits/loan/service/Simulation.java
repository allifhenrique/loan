package com.simulation.credits.loan.service;

import com.simulation.credits.loan.api.SimulationApiDelegate;
import com.simulation.credits.loan.domain.CalculationLoanPmt;
import com.simulation.credits.loan.domain.CalculationLoanStrategy;
import com.simulation.credits.loan.domain.entity.LoanDate;
import com.simulation.credits.loan.http.SnsImpl;
import com.simulation.credits.loan.model.SimulationRequest;
import com.simulation.credits.loan.model.SimulationResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@AllArgsConstructor
@Service
public class Simulation implements SimulationApiDelegate {

    private CalculationLoanStrategy calculationLoanStrategy;
    private SnsImpl sns;

    @Override
    public ResponseEntity<SimulationResponse> simulation(SimulationRequest request) {
        LoanDate loanDate = new LoanDate(request.getValorDesejado(), request.getPrazoMeses(), request.getDataNascimento());

        calculationLoanStrategy = new CalculationLoanPmt();
        BigDecimal pmt = calculationLoanStrategy.calculation(loanDate);

        SimulationResponse response = new SimulationResponse();
        response.setValorTotalPago(pmt.multiply(BigDecimal.valueOf(request.getPrazoMeses())));
        response.setValorParcela(pmt);
        response.setTotalJuros(pmt.multiply(BigDecimal.valueOf(request.getPrazoMeses())).subtract(request.getValorDesejado()));

        //Exemplo de envio de notificacao, que pode ser personalisado como quiser
        //Neste caso, criei vinculo com o meu e-mail
        //sns.sendMessage("Valor pago: "+response.getValorTotalPago()); desabilitado para testes de carga
        return ResponseEntity.ok(response);
    }




}
