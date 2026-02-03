package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimulacionResumenDTO {

    private UUID id;

      @JsonProperty("usuario_id")
    private UUID usuarioId;

      @JsonProperty("fecha_simulacion")
    private LocalDateTime fechaSimulacion;


    @JsonProperty("capital_disponible")
    private BigDecimal capitalDisponible;

     @JsonProperty("ganacia_total")
    private BigDecimal gananciaTotal;

     @JsonProperty("cantidad_productos")
    private BigDecimal cantidadProductos;

    @JsonProperty("retorno_total_porcentaje")
    private BigDecimal retornoTotalPorcentaje;
}
