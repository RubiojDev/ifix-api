package com.rubio.ifix.buys.buy.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyResponseDto {

    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;

    private BigDecimal total;

    private Long providerId;

    private String providerName;

}
