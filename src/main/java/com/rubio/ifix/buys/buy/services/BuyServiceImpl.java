package com.rubio.ifix.buys.buy.services;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyDetailCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.mappers.BuyMapper;
import com.rubio.ifix.buys.buy.entities.Buy;
import com.rubio.ifix.buys.buy.entities.BuyDetail;
import com.rubio.ifix.buys.buy.repositories.BuyRepository;
import com.rubio.ifix.buys.provider.entities.Provider;
import com.rubio.ifix.buys.provider.repositories.ProviderRepository;
import com.rubio.ifix.products.product.entities.Product;
import com.rubio.ifix.products.product.repositories.ProductRepository;
import com.rubio.ifix.shared.exceptions.BadRequestException;
import com.rubio.ifix.shared.exceptions.ResourceNotFoundException;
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
    private final ProductRepository productRepository;
    private final BuyRepository repository;
    private final ProviderRepository providerRepository;

    @Autowired
    public BuyServiceImpl(
            BuyMapper mapper,
            BuyRepository repository,
            ProductRepository productRepository,
            ProviderRepository providerRepository) {

        this.mapper = mapper;
        this.repository = repository;
        this.productRepository = productRepository;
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

        List<Buy> buys = repository.findAllBuyByDate(dateStart, dateEnd);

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
                .orElseThrow(() -> new ResourceNotFoundException("Compra", id));

        return mapper.toBuyWithDetailsResponseDto(buy);
    }

    @Override
    @Transactional(readOnly = true)
    public BuyWithDetailsResponseDto findBuyById(Long id) {

        Buy buy = repository.findBuyByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compra", id));

        return mapper.toBuyWithDetailsResponseDto(buy);
    }

    @Override
    @Transactional
    public BuyWithDetailsResponseDto createNewBuy(BuyCreateDto createDto) {

        Provider provider = providerRepository.findByIdAndDeletedAtIsNull(createDto.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor"));

        Set<Long> productIds = verifyNotIdDuplicated(createDto);
        List<Product> products = productRepository.findAllById(productIds);
        if (productIds.size() != products.size()) {
            throw new ResourceNotFoundException("Uno o mas Productos");
        }

        Map<Long, Product> productMap = new HashMap<>();
        for (Product product : products) {
            productMap.put(product.getId(), product);
        }

        Buy buy = mapper.toEntity(createDto);
        buy.setProvider(provider);

        BigDecimal total = updateStockAndCalculateTotal(buy, productMap);
        buy.setTotal(total);

        Buy saved = repository.save(buy);
        return mapper.toBuyWithDetailsResponseDto(saved);
    }

    @Override
    @Transactional
    public void deleteBuy(Long id) {
        Buy buy = repository.findBuyByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compra"));

        for (BuyDetail detail : buy.getBuyDetailList()) {
            Product product = detail.getProduct();

            if (product.getStock() < detail.getQuantity()) {
                throw new BadRequestException("Stock inconsistente para el producto", product.getId());
            }

            product.setStock(product.getStock() - detail.getQuantity());
        }

        repository.softDeleteById(LocalDateTime.now(), id);
    }

    private Set<Long> verifyNotIdDuplicated(BuyCreateDto createDto) {

        Set<Long> ids = new HashSet<>();
        for (BuyDetailCreateDto detail : createDto.getDetails()) {
            if (!ids.add(detail.getProductId()))
                throw new BadRequestException(
                        "Producto duplicado en el detalle. ID:", detail.getProductId()
                );
        }
        return ids;
    }

    private BigDecimal updateStockAndCalculateTotal(Buy buy, Map<Long, Product> productMap) {
        BigDecimal total = BigDecimal.ZERO;

        for (BuyDetail detail : buy.getBuyDetailList()) {

            Product product = productMap.get(detail.getProduct().getId());
            product.setStock(product.getStock() + detail.getQuantity());
            //Actualizamos la referencia al Producto con los valores para persistir
            detail.setProduct(product);

            BigDecimal totalItem = detail.getPriceBuy().multiply(BigDecimal.valueOf(detail.getQuantity()));
            total = total.add(totalItem);
        }
        return total;
    }
}
