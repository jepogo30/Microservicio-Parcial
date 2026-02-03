package com.tuorg.publications.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tuorg.publications.dto.SimulacionResponseDTO;
import com.tuorg.publications.dto.ProductoSimuladoDTO;
import com.tuorg.publications.dto.SimulacionRequestDTO;

@Service
public class SimulacionService {


public SimulacionRequestDTO simular1(SimulacionRequestDTO request){


    BigDecimal capital = request.getCapitalDisponible();

    List<ProductoSimuladoDTO> productosOrdenados = request.getProductos().stream()
    .filter(p -> p.getPrecio().compareTo(capital) <= 0 )
    .peek(p-> p.setGananciaEsperada(
        p.getPrecio()
        .multiply(p.getPorcentajeGanancia())
        .divide(BigDecimal.valueOf(100))
    ))

    .sorted((a,b) -> b.getGananciaEsperada().compareTo(a.getGananciaEsperada()))
    .toList();


    BigDecimal costoTotal = BigDecimal.ZERO;
    BigDecimal totalGanancia = BigDecimal.ZERO;
    return request;


}

public SimulacionResponseDTO simular(SimulacionRequestDTO request) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'simular'");
}

}
