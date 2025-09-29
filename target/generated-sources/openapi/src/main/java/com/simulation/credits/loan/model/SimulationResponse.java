package com.simulation.credits.loan.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SimulationResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
public class SimulationResponse {

  private BigDecimal valorTotalPago;

  private BigDecimal valorParcela;

  private BigDecimal totalJuros;

  public SimulationResponse valorTotalPago(BigDecimal valorTotalPago) {
    this.valorTotalPago = valorTotalPago;
    return this;
  }

  /**
   * Get valorTotalPago
   * @return valorTotalPago
  */
  @Valid 
  @Schema(name = "valorTotalPago", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("valorTotalPago")
  public BigDecimal getValorTotalPago() {
    return valorTotalPago;
  }

  public void setValorTotalPago(BigDecimal valorTotalPago) {
    this.valorTotalPago = valorTotalPago;
  }

  public SimulationResponse valorParcela(BigDecimal valorParcela) {
    this.valorParcela = valorParcela;
    return this;
  }

  /**
   * Get valorParcela
   * @return valorParcela
  */
  @Valid 
  @Schema(name = "valorParcela", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("valorParcela")
  public BigDecimal getValorParcela() {
    return valorParcela;
  }

  public void setValorParcela(BigDecimal valorParcela) {
    this.valorParcela = valorParcela;
  }

  public SimulationResponse totalJuros(BigDecimal totalJuros) {
    this.totalJuros = totalJuros;
    return this;
  }

  /**
   * Get totalJuros
   * @return totalJuros
  */
  @Valid 
  @Schema(name = "totalJuros", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalJuros")
  public BigDecimal getTotalJuros() {
    return totalJuros;
  }

  public void setTotalJuros(BigDecimal totalJuros) {
    this.totalJuros = totalJuros;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SimulationResponse simulationResponse = (SimulationResponse) o;
    return Objects.equals(this.valorTotalPago, simulationResponse.valorTotalPago) &&
        Objects.equals(this.valorParcela, simulationResponse.valorParcela) &&
        Objects.equals(this.totalJuros, simulationResponse.totalJuros);
  }

  @Override
  public int hashCode() {
    return Objects.hash(valorTotalPago, valorParcela, totalJuros);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SimulationResponse {\n");
    sb.append("    valorTotalPago: ").append(toIndentedString(valorTotalPago)).append("\n");
    sb.append("    valorParcela: ").append(toIndentedString(valorParcela)).append("\n");
    sb.append("    totalJuros: ").append(toIndentedString(totalJuros)).append("\n");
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

