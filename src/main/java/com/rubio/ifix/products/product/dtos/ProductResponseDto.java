package com.rubio.ifix.products.product.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

    private Long id;

    private String sku;

    private String name;

    private Integer stock;

    private BigDecimal price;

    private Long brandId;

    private String brandName;
}
