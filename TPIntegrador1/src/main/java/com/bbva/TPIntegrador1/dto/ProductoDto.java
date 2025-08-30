package com.bbva.TPIntegrador1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoDto {
    private String id;
    private String descripcion;
    private String catalogo;
    private BigDecimal precio;
    private Integer stock;
}

