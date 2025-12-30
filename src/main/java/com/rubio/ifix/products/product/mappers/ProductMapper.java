package com.rubio.ifix.products.product.mappers;

import com.rubio.ifix.products.product.dtos.ProductCreateDto;
import com.rubio.ifix.products.product.dtos.ProductResponseDto;
import com.rubio.ifix.products.product.dtos.ProductUpdateDto;
import com.rubio.ifix.products.product.entities.Product;

public interface ProductMapper {

    Product toEntity(ProductCreateDto dto);

    void updateEntity(Product product, ProductUpdateDto dto);

    ProductResponseDto toResponseDto(Product product);

}
