package com.simulation.credits.loan.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SimulationRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
public class SimulationRequest {

  private BigDecimal valorDesejado;

  private Integer prazoMeses;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dataNascimento;

  public SimulationRequest valorDesejado(BigDecimal valorDesejado) {
    this.valorDesejado = valorDesejado;
    return this;
  }

  /**
   * Get valorDesejado
   * @return valorDesejado
  */
  @Valid 
  @Schema(name = "valorDesejado", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("valorDesejado")
  public BigDecimal getValorDesejado() {
    return valorDesejado;
  }

  public void setValorDesejado(BigDecimal valorDesejado) {
    this.valorDesejado = valorDesejado;
  }

  public SimulationRequest prazoMeses(Integer prazoMeses) {
    this.prazoMeses = prazoMeses;
    return this;
  }

  /**
   * Get prazoMeses
   * @return prazoMeses
  */
  
  @Schema(name = "prazoMeses", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("prazoMeses")
  public Integer getPrazoMeses() {
    return prazoMeses;
  }

  public void setPrazoMeses(Integer prazoMeses) {
    this.prazoMeses = prazoMeses;
  }

  public SimulationRequest dataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
    return this;
  }

  /**
   * Get dataNascimento
   * @return dataNascimento
  */
  @Valid 
  @Schema(name = "dataNascimento", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dataNascimento")
  public LocalDate getDataNascimento() {
    return dataNascimento;
  }

  public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SimulationRequest simulationRequest = (SimulationRequest) o;
    return Objects.equals(this.valorDesejado, simulationRequest.valorDesejado) &&
        Objects.equals(this.prazoMeses, simulationRequest.prazoMeses) &&
        Objects.equals(this.dataNascimento, simulationRequest.dataNascimento);
  }

  @Override
  public int hashCode() {
    return Objects.hash(valorDesejado, prazoMeses, dataNascimento);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SimulationRequest {\n");
    sb.append("    valorDesejado: ").append(toIndentedString(valorDesejado)).append("\n");
    sb.append("    prazoMeses: ").append(toIndentedString(prazoMeses)).append("\n");
    sb.append("    dataNascimento: ").append(toIndentedString(dataNascimento)).append("\n");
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

