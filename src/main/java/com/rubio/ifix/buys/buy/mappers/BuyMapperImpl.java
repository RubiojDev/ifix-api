package com.rubio.ifix.buys.buy.mappers;

import com.rubio.ifix.buys.buy.dtos.*;
import com.rubio.ifix.buys.buy.models.Buy;
import com.rubio.ifix.buys.buy.models.BuyDetail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BuyMapperImpl implements BuyMapper{
    @Override
    public Buy toEntity(BuyCreateDto dto) {
        if (dto == null) return null;//evitar el uso de null al retornar

        Buy buy = new Buy();
        /*List<BuyDetail> details = new ArrayList<>();

        for (BuyDetailCreateDto detailDto : dto.getDetails()) {
            details.add(toDetailEntity(detailDto));


        }

        //buy.setTotal(dto.getTotal());

        buy.setBuyDetailList(details);*/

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
        if (buy == null) return null;

        BuyResponseDto responseDto = new BuyResponseDto();
        responseDto.setId(buy.getId());
        responseDto.setCreatedAt(buy.getCreatedAt());
        responseDto.setDeletedAt(buy.getDeletedAt());
        responseDto.setProviderId(buy.getProvider().getId());
        responseDto.setProviderName(buy.getProvider().getName());

        return responseDto;
    }

    @Override
    public BuyWithDetailsResponseDto toBuyWithDetailsResponseDto(Buy buy) {
        if (buy == null) return null;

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
        detailDto.setAmount(buyDetail.getAmount());
        detailDto.setPriceBuy(buyDetail.getPriceBuy());

        return detailDto;
    }

    private BuyDetail toDetailEntity(BuyDetailCreateDto detailDto) {
        BuyDetail detail = new BuyDetail();

        detail.setPriceBuy(detailDto.getPriceBuy());
        detail.setAmount(detailDto.getAmount());

        /*Product product = new Product();
        product.setId(detailDto.getProductId());

        detail.setProduct(product);*/

        return detail;
    }
}
