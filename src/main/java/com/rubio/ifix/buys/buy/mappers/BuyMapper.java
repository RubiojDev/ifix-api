package com.rubio.ifix.buys.buy.mappers;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyDetailCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.models.Buy;
import com.rubio.ifix.buys.buy.models.BuyDetail;

public interface BuyMapper {

    Buy toEntity(BuyCreateDto dto);

    BuyResponseDto toResponseDto(Buy buy);

    BuyWithDetailsResponseDto toBuyWithDetailsResponseDto(Buy buy);

}
