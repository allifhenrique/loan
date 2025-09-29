package com.simulation.credits.loan.api;

import com.simulation.credits.loan.model.ErrorResponse;
import com.simulation.credits.loan.model.SimulationRequest;
import com.simulation.credits.loan.model.SimulationResponse;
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
 * A delegate to be called by the {@link SimulationApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
public interface SimulationApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /simulation : Criar uma simulação
     *
     * @param simulationRequest  (required)
     * @return Simulação realizada (status code 200)
     *         or Error (status code 500)
     * @see SimulationApi#simulation
     */
    default ResponseEntity<SimulationResponse> simulation(SimulationRequest simulationRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"valorParcela\" : 6.027456183070403, \"totalJuros\" : 1.4658129805029452, \"valorTotalPago\" : 0.8008281904610115 }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
