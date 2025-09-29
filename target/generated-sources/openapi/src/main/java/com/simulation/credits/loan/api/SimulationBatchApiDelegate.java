package com.simulation.credits.loan.api;

import com.simulation.credits.loan.model.ErrorResponse;
import com.simulation.credits.loan.model.SimulationBatchRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link SimulationBatchApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
public interface SimulationBatchApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /simulation/lote : Criar simulacoes em lote
     *
     * @param simulationBatchRequest  (required)
     * @return Simulaçoes recebidas com sucesso (status code 201)
     *         or Error (status code 500)
     * @see SimulationBatchApi#simulationBatch
     */
    default ResponseEntity<Void> simulationBatch(SimulationBatchRequest simulationBatchRequest) {
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
