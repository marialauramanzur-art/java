package com.bbva.TPIntegrador1.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "producto")
public class Producto {
    @Id
    private String id;
    private String descripcion;
    private String catalogo;
    private BigDecimal precio;
    private Integer stock;
}
