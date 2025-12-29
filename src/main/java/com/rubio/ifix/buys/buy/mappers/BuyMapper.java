package com.rubio.ifix.buys.buy.mappers;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.entities.Buy;

public interface BuyMapper {

    Buy toEntity(BuyCreateDto dto);

    BuyResponseDto toResponseDto(Buy buy);

    BuyWithDetailsResponseDto toBuyWithDetailsResponseDto(Buy buy);

}
