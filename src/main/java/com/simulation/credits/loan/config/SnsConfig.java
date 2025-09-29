package com.simulation.credits.loan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.sns.SnsClient;

@Configuration
public class SnsConfig {
/** desabilitado para envio do projeto, pois teria que criar um acesso para ficar up com sucesso
    @Bean
    public SnsClient snsClient() {
        return SnsClient.builder().build();
    }
    */
}