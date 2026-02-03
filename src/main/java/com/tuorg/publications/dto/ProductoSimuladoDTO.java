package com.tuorg.publications.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductoSimuladoDTO {

    private String nombre;
    private BigDecimal precio;
    private BigDecimal porcentajeGanancia;

    //Calculo por el sistema
    private BigDecimal gananciaEsperada;

}