package com.rubio.ifix.buys.buy.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyCreateDto {

    @NotNull(message = "Debe enviar el id del proveedor")
    private Long providerId;

    @NotEmpty(message = "Se necesita los detalles de la compra")
    @Valid
    private List<BuyDetailCreateDto> details;
}
