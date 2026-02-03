package com.tuorg.publications.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table( name = "productos")
@Data
public class ProductoFinanciero {

    @Id
    @GeneratedValue
    private UUID id;

    private String nombre;

    private String descripcion;

    private BigDecimal costo;

    @Column(name = "porcentaje_retorno")
    private BigDecimal porcentajeRetorno;


    private Boolean activo;

}
