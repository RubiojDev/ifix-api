package com.rubio.ifix.buys.buy.services;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyDetailCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.mappers.BuyMapper;
import com.rubio.ifix.buys.buy.models.Buy;
import com.rubio.ifix.buys.buy.models.BuyDetail;
import com.rubio.ifix.buys.buy.repositories.BuyRepository;
import com.rubio.ifix.buys.provider.models.Provider;
import com.rubio.ifix.buys.provider.repositories.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class BuyServiceImpl implements BuyService {

    private final BuyMapper mapper;
    private final BuyRepository repository;
    private final ProviderRepository providerRepository;

    @Autowired
    public BuyServiceImpl(
            BuyRepository repository,
            BuyMapper mapper,
            ProviderRepository providerRepository) {

        this.mapper = mapper;
        this.repository = repository;
        this.providerRepository = providerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BuyResponseDto> getAllBuys() {

        List<Buy> buys = repository.findAllBuy();

        List<BuyResponseDto> responseDtoList = new ArrayList<>();

        for (Buy buy : buys) {
            responseDtoList.add(mapper.toResponseDto(buy));
        }

        return responseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BuyResponseDto> findBuyByDate(LocalDate createAt) {

        LocalDateTime dateStart = createAt.atStartOfDay();
        LocalDateTime dateEnd = createAt.plusDays(1).atStartOfDay();

        List<Buy> buys = repository.findAllBuyByDate(
                dateStart,
                dateEnd
        );

        List<BuyResponseDto> responseDtoList = new ArrayList<>();

        for (Buy buy : buys) {
            responseDtoList.add(mapper.toResponseDto(buy));
        }

        return responseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BuyResponseDto> getAllBuysDeleted() {

        List<Buy> buys = repository.findAllBuyDeleted();

        List<BuyResponseDto> responseDtoList = new ArrayList<>();

        for (Buy buy : buys) {
            responseDtoList.add(mapper.toResponseDto(buy));
        }

        return responseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public BuyWithDetailsResponseDto findBuyDeletedById(Long id) {

        Buy buy = repository.findBuyDeletedByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        return mapper.toBuyWithDetailsResponseDto(buy);

    }

    @Override
    @Transactional(readOnly = true)
    public BuyWithDetailsResponseDto findBuyById(Long id) {

        Buy buy = repository.findBuyByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        return mapper.toBuyWithDetailsResponseDto(buy);

    }

    @Override
    @Transactional
    public BuyWithDetailsResponseDto createNewBuy(BuyCreateDto createDto) {

        Provider provider = providerRepository.findByIdAndDeletedAtIsNull(createDto.getProviderId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado o eliminado"));

        Buy buy = mapper.toEntity(createDto);
        buy.setProvider(provider);

        Set<Long> productIds = new HashSet<>();
        for (BuyDetailCreateDto detail : createDto.getDetails()) {
            if (!productIds.add(detail.getProductId()))
                throw new RuntimeException(
                        "Producto duplicado en el detalle. ID: " + detail.getProductId()
                );
        }

        List<Product> products = productRepository.findAllById(productIds);

        if (productIds.size() != products.size()) {
            throw new RuntimeException("Uno o mas productos no encontrados");
        }

        Map<Long, Product> productMap = new HashMap<>();

        for (Product product : products) {
            productMap.put(product.getId(), product);
        }

        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < buy.getBuyDetailList().size(); i++) {
            BuyDetail detail = buy.getBuyDetailList().get(i);
            BuyDetailCreateDto detailDto = createDto.getDetails().get(i);

            Product product = productMap.get(detailDto.getProductId());
            product.setStock(product.getStock() + detail.getAmount());
            detail.setProduct(product);


            BigDecimal totalItem = detail.getPriceBuy().multiply(BigDecimal.valueOf(detail.getAmount()));
            total = total.add(totalItem);
        }

        buy.setTotal(total);

        Buy saved = repository.save(buy);

        return mapper.toBuyWithDetailsResponseDto(saved);
    }

    @Override
    @Transactional
    public void deleteBuy(Long id) {
        Buy buy = repository.findBuyByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        for (BuyDetail detail : buy.getBuyDetailList()) {
            Product product = detail.getProduct();

            if (product.getStock() < detail.getAmount()) {
                throw new IllegalStateException("Stock inconsistente para el producto " + product.getId());
            }

            product.setStock(product.getStock() - detail.getAmount());
        }


        repository.softDeleteById(LocalDateTime.now(), id);

    }


}
