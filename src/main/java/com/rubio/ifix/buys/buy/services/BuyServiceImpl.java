package com.rubio.ifix.buys.buy.services;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyDetailCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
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
import java.util.ArrayList;
import java.util.List;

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

        List<Buy> buys = repository.findAllByDeletedAtIsNullOrderByCreatedAtDesc();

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

        List<Buy> buys = repository.findAllByCreatedAtBetweenAndDeletedAtIsNullOrderByCreatedAtDesc(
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

        List<Buy> buys = repository.findAllByDeletedAtIsNotNullOrderByDeletedAtDesc();

        List<BuyResponseDto> responseDtoList = new ArrayList<>();

        for (Buy buy : buys) {
            responseDtoList.add(mapper.toResponseDto(buy));
        }

        return responseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public BuyResponseDto findBuyById(Long id) {

        Buy buy = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        return mapper.toResponseDto(buy);

    }

    @Override
    @Transactional
    public BuyResponseDto createNewBuy(BuyCreateDto createDto) {

        Provider provider = providerRepository.findByIdAndDeletedAtIsNull(createDto.getProviderId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado o eliminado"));

        Buy buy = mapper.toEntity(createDto);
        buy.setProvider(provider);


        //List<BuyDetail> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (BuyDetail detail : buy.getBuyDetailList()) {
            productRepository.findById(detail.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            BigDecimal totalItem = detail.getPriceBuy().multiply(BigDecimal.valueOf(detail.getAmount()));
            total = total.add(totalItem);
        }

        buy.setTotal(total);

        Buy saved = repository.save(buy);

        return mapper.toResponseDto(saved);
    }

    @Override
    @Transactional
    public void deleteBuy(Long id) {

        Buy buy = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        repository.softDeleteById(LocalDateTime.now(), id);
    }
}
