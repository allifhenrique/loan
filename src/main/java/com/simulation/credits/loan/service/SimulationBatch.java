package com.simulation.credits.loan.service;

import com.simulation.credits.loan.api.SimulationBatchApiDelegate;
import com.simulation.credits.loan.model.SimulationBatchRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class SimulationBatch implements SimulationBatchApiDelegate {

    @Override
    public ResponseEntity<Void> simulationBatch(SimulationBatchRequest simulationBatchRequest){
        //Enviar simulationBatchRequest para um evento, um topico kafka
        //O motor de simulacao devera ficar em um outro servico que terá como responsabilidade receber essa mensagem e processar
        //Ao finalizar cada processamento poderá criar outro evento para disparar os e-mail
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
