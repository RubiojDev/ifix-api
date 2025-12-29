package com.rubio.ifix.buys.provider.services;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;

import java.util.List;

public interface ProviderService {

    List<ProviderResponseDto> getAllProviders();

    List<ProviderResponseDto> findProvidersByName(String name);

    ProviderResponseDto findProviderById(Long id);

    ProviderResponseDto createNewProvider(ProviderCreateDto providerCreateDto);

    ProviderResponseDto updateProvider(Long id, ProviderUpdateDto providerUpdateDto);

    void deleteProvider(Long id);

}
