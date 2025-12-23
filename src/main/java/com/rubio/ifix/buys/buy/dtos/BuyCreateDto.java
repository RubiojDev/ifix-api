package com.rubio.ifix.buys.buy.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyCreateDto {

    /*@NotNull(message = "El total no puede estar vacio")
    @DecimalMin(value = "0.0", message = "No se aceptan valores menores a 0")
    private BigDecimal total;*/

    @NotNull(message = "Debe enviar el id del proveedor")
    private Long providerId;

    @NotEmpty(message = "Se necesita los detalles de la compra")
    @Valid
    private List<BuyDetailCreateDto> details;
}
