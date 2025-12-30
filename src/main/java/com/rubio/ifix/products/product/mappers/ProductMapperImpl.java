package com.rubio.ifix.products.product.mappers;

import com.rubio.ifix.products.product.dtos.ProductCreateDto;
import com.rubio.ifix.products.product.dtos.ProductResponseDto;
import com.rubio.ifix.products.product.dtos.ProductUpdateDto;
import com.rubio.ifix.products.product.entities.Product;
import com.rubio.ifix.shared.exceptions.BadRequestException;
import com.rubio.ifix.shared.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class ProductMapperImpl implements ProductMapper {
    @Override
    public Product toEntity(ProductCreateDto dto) {
        if (dto == null) throw new BadRequestException("ProductCreateDto");

        Product product = new Product();
        product.setName(dto.getName());
        product.setStock(dto.getStock());
        product.setPrice(dto.getPrice());

        return product;
    }

    @Override
    public void updateEntity(Product product, ProductUpdateDto dto) {
        //Recordar Revisar en el service el Brand por si se quiere cambiar
        if (dto.getName() != null && !dto.getName().isBlank()) product.setName(dto.getName());

        if (dto.getPrice() != null) product.setPrice(dto.getPrice());

    }

    @Override
    public ProductResponseDto toResponseDto(Product product) {
        if (product == null) throw new ResourceNotFoundException("Product");

        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setId(product.getId());
        responseDto.setSku(product.getSku());
        responseDto.setName(product.getName());
        responseDto.setStock(product.getStock());
        responseDto.setPrice(product.getPrice());
        //OJO riesgo de jpa lazy, traerlo ya cargado el brand
        responseDto.setBrandId(product.getBrand().getId());
        responseDto.setBrandName(product.getBrand().getName());

        return responseDto;
    }
}
