package com.rubio.ifix.buys.provider.services;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.mappers.ProviderMapper;
import com.rubio.ifix.buys.provider.models.Provider;
import com.rubio.ifix.buys.provider.repositories.ProviderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProviderServiceImpl implements ProviderService{

    private final ProviderRepository repository;
    private final ProviderMapper mapper;

    @Autowired
    public ProviderServiceImpl(ProviderRepository repository, ProviderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<ProviderResponseDto> getAllProviders() {

        List<Provider> providers = repository.findAllByDeletedAtIsNullOrderByName();

        List<ProviderResponseDto> providerResponseDtoList = new ArrayList<>();

        for (Provider provider : providers) {
            providerResponseDtoList.add(mapper.toResponseDto(provider));
        }

        return providerResponseDtoList;
    }

    @Override
    public List<ProviderResponseDto> findProvidersByName(String name) {

        List<Provider> providers = repository.findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(name);

        List<ProviderResponseDto> providerResponseDtoList = new ArrayList<>();

        for (Provider provider : providers) {
            providerResponseDtoList.add(mapper.toResponseDto(provider));
        }

        return providerResponseDtoList;
    }

    @Override
    public ProviderResponseDto findProviderById(Long id) {
        Optional<Provider> provider = repository.findByIdAndDeletedAtIsNull(id);

        if (provider.isPresent()) {
            return mapper.toResponseDto(provider.get());
        }

        //Modificar por personalizada
        throw new RuntimeException(
          "Proveedor no encontrado"
        );
    }

    @Override
    public ProviderResponseDto createNewProvider(ProviderCreateDto providerCreateDto) {

        String name = providerCreateDto.getName();
        Optional<Provider> providerConsulted = repository
                .findByNameIgnoreCaseAndDeletedAtIsNull(name);

        if (providerConsulted.isPresent()) {
            //Modificar por personalizada
            throw new RuntimeException(
                    "Ya existe el proveedor " + name
            );
        }

        Provider provider = mapper.toEntity(providerCreateDto);

        repository.save(provider);

        return mapper.toResponseDto(provider);

    }

    @Override
    public ProviderResponseDto updateProvider(Long id, ProviderUpdateDto providerUpdateDto) {

        Provider provider = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado")//Excepcion personalizada
                );

        mapper.updateEntity(provider, providerUpdateDto);
        repository.save(provider);

        return mapper.toResponseDto(provider);
    }

    @Override
    public void deleteProvider(Long id) {
        Provider provider = repository.findByIdAndDeletedAtIsNull(id)
                        .orElseThrow(() -> new RuntimeException(
                                "Proveedor no encontrado")
                        );

        repository.softDeleteById(LocalDateTime.now(), provider.getId());
        //Talves deberia verificar si no tiene compras en ese caso borrarlo completamente si no softdelete
    }
}
