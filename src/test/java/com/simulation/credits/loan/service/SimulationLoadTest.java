package com.simulation.credits.loan.service;

import com.simulation.credits.loan.model.SimulationRequest;
import com.simulation.credits.loan.model.SimulationResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class SimulationLoadTest {

    @Autowired
    private Simulation simulation;

    //Esse teste tem como objetivo realizar um teste de carga a variavel threads fica responsaval por definir a quantidade de threads a serem criadas
    @Test
    void loadTest() throws InterruptedException {
        int threads = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threads);

        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                SimulationRequest request = new SimulationRequest();
                request.setValorDesejado(BigDecimal.valueOf(10000));
                request.setPrazoMeses(12);
                request.setDataNascimento(LocalDate.now());
                ResponseEntity<SimulationResponse> response = simulation.simulation(request);

                assertNotNull(response, "A resposta não deve ser nula");
                assertEquals(200, response.getStatusCodeValue(), "Status HTTP deve ser 200");
                assertNotNull(response.getBody(), "O corpo da resposta não deve ser nulo");
                assertTrue(response.getBody().getValorTotalPago().doubleValue() > 0, "Valor total pago deve ser positivo");
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }

    //teste para verificar o tempo de resposta
    @Test
    void timeReponseTest() {
        SimulationRequest request = new SimulationRequest();
        request.setValorDesejado(BigDecimal.valueOf(10000));
        request.setPrazoMeses(12);
        request.setDataNascimento(LocalDate.now());

        long start = System.currentTimeMillis();
        simulation.simulation(request);
        long end = System.currentTimeMillis();

        long tempoResposta = end - start;
        assertTrue(tempoResposta < 500, "Tempo de resposta deve ser menor que 500ms. Tempo gasto: "+ tempoResposta);
    }
}
