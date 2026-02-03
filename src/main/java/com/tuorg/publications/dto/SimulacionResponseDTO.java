package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimulacionResponseDTO {

    private UUID id;

    @JsonProperty("usuario_id")
    private UUID usuarioId;

    @JsonProperty("fecha_simulacion")
    private LocalDateTime fehcaSimulacion;

    @JsonProperty("capital_disponible")
    private BigDecimal capitalDisponible;

    @JsonProperty("productos_seleccionados")
    private List<ProductoSeleccionadoDTO> productosSeleccionados;

    @JsonProperty("costo_total")
    private BigDecimal costoTotal;

    @JsonProperty("capital_restante")
    private BigDecimal capitalRestante;

     @JsonProperty("ganacia_total")
    private BigDecimal gananciaTotal;

     @JsonProperty("retorno_total_porcentaje")
    private BigDecimal retornoTotalPorcentaje;


    private String mensaje;


    public Collection<ProductoSeleccionadoDTO> getProductos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getProductos'");
    }

}
