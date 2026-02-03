package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "simulaciones")
@Data
public class Simulacion {


    @Id
    @GeneratedValue
    private UUID id;


    private UUID usuarioId;

    private LocalDateTime fechaSimulacion;

    private BigDecimal capitalDisponible;

    private BigDecimal gananciaTotal;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "simulacion_id")
    private List<SimulacionDetalle> detalles;
    

}
