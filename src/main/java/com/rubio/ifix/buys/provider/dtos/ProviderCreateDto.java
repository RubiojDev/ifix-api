package com.rubio.ifix.buys.provider.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProviderCreateDto {

    @NotBlank(message = "Nombre obligatorio")
    private String name;
//permite +nn nnn nnn nnn
    @Pattern(regexp = "^$|^(\\+\\d{1,3}\\s)?(\\d{1,4}\\s)*\\d{1,4}$", message = "Telefono no valido")
    private String phone;

    @Email(message = "Email no valido")
    private String email;

    private String address;

    private String description;

}
