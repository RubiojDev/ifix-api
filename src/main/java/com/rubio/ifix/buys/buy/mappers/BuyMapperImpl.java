package com.rubio.ifix.buys.buy.mappers;

import com.rubio.ifix.buys.buy.dtos.*;
import com.rubio.ifix.buys.buy.entities.Buy;
import com.rubio.ifix.buys.buy.entities.BuyDetail;
import com.rubio.ifix.products.product.entities.Product;
import com.rubio.ifix.shared.exceptions.BadRequestException;
import com.rubio.ifix.shared.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BuyMapperImpl implements BuyMapper{

    @Override
    public Buy toEntity(BuyCreateDto dto) {
        if (dto == null) throw new BadRequestException("BuyCreateDto");

        Buy buy = new Buy();

        if (dto.getDetails() != null) {
            for (BuyDetailCreateDto detailDto : dto.getDetails()) {
                BuyDetail detail = toDetailEntity(detailDto);
                buy.addDetail(detail);
            }
        }

        return buy;
    }

    @Override
    public BuyResponseDto toResponseDto(Buy buy) {
        if (buy == null) throw new ResourceNotFoundException("Buy");

        BuyResponseDto responseDto = new BuyResponseDto();
        responseDto.setId(buy.getId());
        responseDto.setCreatedAt(buy.getCreatedAt());
        //responseDto.setDeletedAt(buy.getDeletedAt());
        responseDto.setTotal(buy.getTotal());
        responseDto.setProviderId(buy.getProvider().getId());
        responseDto.setProviderName(buy.getProvider().getName());

        return responseDto;
    }

    @Override
    public BuyWithDetailsResponseDto toBuyWithDetailsResponseDto(Buy buy) {
        if (buy == null) throw new ResourceNotFoundException("Buy");

        BuyWithDetailsResponseDto responseDto = new BuyWithDetailsResponseDto();
        List<BuyDetailResponseDto> details = new ArrayList<>();

        if (buy.getBuyDetailList() != null) {
            for (BuyDetail detail : buy.getBuyDetailList()) {
                details.add(toDetailDto(detail));
            }
        }

        responseDto.setBuy(toResponseDto(buy));
        responseDto.setDetails(details);

        return responseDto;
    }

    private BuyDetailResponseDto toDetailDto(BuyDetail buyDetail) {

        BuyDetailResponseDto detailDto = new BuyDetailResponseDto();
        detailDto.setProductId(buyDetail.getProduct().getId());
        detailDto.setProductName(buyDetail.getProduct().getName());
        detailDto.setQuantity(buyDetail.getQuantity());
        detailDto.setPriceBuy(buyDetail.getPriceBuy());

        return detailDto;
    }

    private BuyDetail toDetailEntity(BuyDetailCreateDto detailDto) {
        BuyDetail detail = new BuyDetail();

        detail.setPriceBuy(detailDto.getPriceBuy());
        detail.setQuantity(detailDto.getQuantity());

        Product product = new Product();
        product.setId(detailDto.getProductId());
        detail.setProduct(product);

        return detail;
    }
}
