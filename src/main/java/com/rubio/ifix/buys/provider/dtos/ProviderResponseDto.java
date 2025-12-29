package com.rubio.ifix.buys.provider.dtos;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProviderResponseDto {

    private Long id;

    private String name;

    private String phone;

    private String email;

    private String address;

    private LocalDateTime createdAt;

    private String description;

}
