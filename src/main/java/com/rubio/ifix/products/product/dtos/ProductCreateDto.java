package com.rubio.ifix.products.product.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateDto {

    @NotNull(message = "Se necesita el id de la Marca")
    private Long brandId;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String name;

    @NotNull(message = "Se necesita la cantidad")
    @Min(value = 0, message = "No se permite stock negativo")
    private Integer stock;

    @NotNull(message = "Se necesita el precio")
    @DecimalMin(value = "0.0", message = "No se permiten precios negativos")
    private BigDecimal price;
}
