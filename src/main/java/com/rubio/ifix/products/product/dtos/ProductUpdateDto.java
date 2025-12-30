package com.rubio.ifix.products.product.dtos;

import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateDto {

    private Long brandId;

    private String name;

    @DecimalMin(value = "0.0", message = "No se permiten precios negativos")
    private BigDecimal price;
}
