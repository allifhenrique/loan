package com.simulation.credits.loan.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.simulation.credits.loan.model.SimulationRequest;
import java.util.ArrayList;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SimulationBatchRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
public class SimulationBatchRequest {

  @Valid
  private List<@Valid SimulationRequest> simulations;

  public SimulationBatchRequest simulations(List<@Valid SimulationRequest> simulations) {
    this.simulations = simulations;
    return this;
  }

  public SimulationBatchRequest addSimulationsItem(SimulationRequest simulationsItem) {
    if (this.simulations == null) {
      this.simulations = new ArrayList<>();
    }
    this.simulations.add(simulationsItem);
    return this;
  }

  /**
   * Get simulations
   * @return simulations
  */
  @Valid @Size(min = 1, max = 5000) 
  @Schema(name = "simulations", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("simulations")
  public List<@Valid SimulationRequest> getSimulations() {
    return simulations;
  }

  public void setSimulations(List<@Valid SimulationRequest> simulations) {
    this.simulations = simulations;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SimulationBatchRequest simulationBatchRequest = (SimulationBatchRequest) o;
    return Objects.equals(this.simulations, simulationBatchRequest.simulations);
  }

  @Override
  public int hashCode() {
    return Objects.hash(simulations);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SimulationBatchRequest {\n");
    sb.append("    simulations: ").append(toIndentedString(simulations)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

