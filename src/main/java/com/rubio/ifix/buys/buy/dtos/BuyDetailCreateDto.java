package com.rubio.ifix.buys.buy.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyDetailCreateDto {

    @NotNull(message = "Se necesita el id del producto")
    private Long productId;

    @Min(value = 1, message = "Cantidad no puede ser menor a 1")
    @NotNull(message = "Se necesita la cantidad")
    private Integer quantity;

    @NotNull(message = "Se necesita el precio de compra")
    @DecimalMin(value = "0.0", inclusive = false, message = "Precio de compra no puede ser menor a 0")
    private BigDecimal priceBuy;
}
