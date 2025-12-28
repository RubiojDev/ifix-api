package com.rubio.ifix.buys.buy.services;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.models.Buy;

import java.time.LocalDate;
import java.util.List;

public interface BuyService {

    List<BuyResponseDto> getAllBuys();

    List<BuyResponseDto> findBuyByDate(LocalDate createAt);

    List<BuyResponseDto> getAllBuysDeleted();

    BuyWithDetailsResponseDto findBuyDeletedById(Long id);

    BuyWithDetailsResponseDto findBuyById(Long id);

    BuyWithDetailsResponseDto createNewBuy(BuyCreateDto createDto);

    void deleteBuy(Long id);
}
