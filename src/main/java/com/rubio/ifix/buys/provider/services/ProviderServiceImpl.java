package com.rubio.ifix.buys.provider.services;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.mappers.ProviderMapper;
import com.rubio.ifix.buys.provider.entities.Provider;
import com.rubio.ifix.buys.provider.repositories.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProviderServiceImpl implements ProviderService{

    private final ProviderRepository repository;
    private final ProviderMapper mapper;

    @Autowired
    public ProviderServiceImpl(ProviderRepository repository, ProviderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProviderResponseDto> getAllProviders() {

        List<Provider> providers = repository.findAllByDeletedAtIsNullOrderByName();

        List<ProviderResponseDto> providerResponseDtoList = new ArrayList<>();

        for (Provider provider : providers) {
            providerResponseDtoList.add(mapper.toResponseDto(provider));
        }

        return providerResponseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProviderResponseDto> findProvidersByName(String name) {

        List<Provider> providers = repository.findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(name);

        List<ProviderResponseDto> providerResponseDtoList = new ArrayList<>();

        for (Provider provider : providers) {
            providerResponseDtoList.add(mapper.toResponseDto(provider));
        }

        return providerResponseDtoList;
    }

    @Override
    @Transactional(readOnly = true)
    public ProviderResponseDto findProviderById(Long id) {
        Provider provider = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->new RuntimeException("Proveedor no encontrado"));

        return mapper.toResponseDto(provider);
    }

    @Override
    @Transactional
    public ProviderResponseDto createNewProvider(ProviderCreateDto providerCreateDto) {

        String name = providerCreateDto.getName();
        Optional<Provider> providerConsulted = repository.findByNameIgnoreCase(name);
        Provider provider;

        if (providerConsulted.isPresent()) {
            provider = providerConsulted.get();

            if (provider.getDeletedAt() == null) {
                //Modificar por personalizada
                throw new RuntimeException("Ya existe el proveedor " + name);
            }

            reactivateAndUpdateProvider(providerCreateDto, provider);
        } else {
            provider = mapper.toEntity(providerCreateDto);
        }

        repository.save(provider);
        return mapper.toResponseDto(provider);
    }

    @Override
    @Transactional
    public ProviderResponseDto updateProvider(Long id, ProviderUpdateDto providerUpdateDto) {

        Provider provider = repository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado")//Excepcion personalizada
                );

        mapper.updateEntity(provider, providerUpdateDto);
        repository.save(provider);

        return mapper.toResponseDto(provider);
    }

    @Override
    @Transactional
    public void deleteProvider(Long id) {
        Provider provider = repository.findByIdAndDeletedAtIsNull(id)
                        .orElseThrow(() -> new RuntimeException(
                                "Proveedor no encontrado")
                        );

        repository.softDeleteById(LocalDateTime.now(), provider.getId());
    }

    private void reactivateAndUpdateProvider(ProviderCreateDto providerCreateDto, Provider provider) {
        provider.setDeletedAt(null);
        ProviderUpdateDto updateDto = new ProviderUpdateDto();
        updateDto.setPhone(providerCreateDto.getPhone());
        updateDto.setEmail(providerCreateDto.getEmail());
        updateDto.setAddress(providerCreateDto.getAddress());
        updateDto.setDescription(providerCreateDto.getDescription());
        mapper.updateEntity(provider, updateDto);
    }

}
