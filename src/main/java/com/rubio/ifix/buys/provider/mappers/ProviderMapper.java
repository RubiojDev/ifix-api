package com.rubio.ifix.buys.provider.mappers;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.entities.Provider;

public interface ProviderMapper {

    Provider toEntity(ProviderCreateDto dto);

    void updateEntity(Provider provider, ProviderUpdateDto dto);

    ProviderResponseDto toResponseDto(Provider provider);
}
