package com.tuorg.publications.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimulacionRequestDTO {

    @JsonProperty("usuario_id")
    private UUID usuarioId;

    @JsonProperty("capital_disponible")
    private BigDecimal capitalDisponible;


    private List<ProductoSimuladoDTO> productos;

}
