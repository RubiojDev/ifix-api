package com.rubio.ifix.buys.provider.mappers;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.entities.Provider;
import com.rubio.ifix.shared.exceptions.BadRequestException;
import com.rubio.ifix.shared.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapperImpl implements ProviderMapper {

    @Override
    public Provider toEntity(ProviderCreateDto dto) {
        if (dto == null) throw new BadRequestException("ProviderCreateDto");

        Provider provider = new Provider();
        provider.setName(dto.getName());
        provider.setPhone(dto.getPhone());
        provider.setEmail(dto.getEmail());
        provider.setAddress(dto.getAddress());
        provider.setDescription(dto.getDescription());

        return provider;
    }

    @Override
    public void updateEntity(Provider provider, ProviderUpdateDto dto) {

        if (dto.getAddress() != null) provider.setAddress(nullIfEmpty(dto.getAddress()));

        if (dto.getDescription() != null) provider.setDescription(nullIfEmpty(dto.getDescription()));

        if (dto.getPhone() != null) provider.setPhone(nullIfEmpty(dto.getPhone()));

        if (dto.getEmail() != null) provider.setEmail(nullIfEmpty(dto.getEmail()));
    }

    @Override
    public ProviderResponseDto toResponseDto(Provider provider) {
        if (provider==null) throw new ResourceNotFoundException("Proveedor");

        ProviderResponseDto responseDto = new ProviderResponseDto();
        responseDto.setId(provider.getId());
        responseDto.setName(provider.getName());
        responseDto.setEmail(provider.getEmail());
        responseDto.setPhone(provider.getPhone());
        responseDto.setAddress(provider.getAddress());
        responseDto.setCreatedAt(provider.getCreatedAt());
        responseDto.setDescription(provider.getDescription());

        return responseDto;
    }

    private String nullIfEmpty(String value) {
        if (value.isEmpty()) return null;

        return value;
    }
}
