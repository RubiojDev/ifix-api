package com.rubio.ifix.buys.provider.mappers;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.entities.Provider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class ProviderMapperImplTest {

    @InjectMocks
    private ProviderMapperImpl providerMapper;

    Provider provider;
    ProviderCreateDto createDto;
    ProviderUpdateDto updateDto;

    @BeforeEach
    void setUp() {

        provider = new Provider();
        provider.setId(1L);
        provider.setName("Proveedor1");
        provider.setPhone("+569 111 111 11");
        provider.setEmail("proveedor1@correo.com");
        provider.setAddress("Santiago Centro");
        provider.setCreatedAt(LocalDateTime.parse("2025-12-15T16:20:00"));
        provider.setDeletedAt(null);
        provider.setDescription("Primer Proveedor Agregado");

        createDto = new ProviderCreateDto();
        createDto.setName("Proveedor1");
        createDto.setPhone("+569 111 111 11");
        createDto.setEmail("proveedor1@correo.com");
        createDto.setAddress("Santiago Centro");
        createDto.setDescription("Primer Proveedor Agregado");

        updateDto = new ProviderUpdateDto();
    }

    @Test
    void testToEntityWhenIsNotNull() {
        //When
        Provider result = providerMapper.toEntity(createDto);

        //Then
        assertThat(result).as("Provider Null").isNotNull();
        assertThat(result.getId()).as("ID: Debe ser null").isNull();
        assertThat(result.getCreatedAt()).as("createdAt: Debe ser null").isNull();
        assertThat(result.getDeletedAt()).as("deletedAt: Debe ser null").isNull();
        assertThat(result.getName()).as("name: Distinto").isEqualTo(createDto.getName());
        assertThat(result.getPhone()).as("phone: Distinto").isEqualTo(createDto.getPhone());
        assertThat(result.getEmail()).as("email: Distinto").isEqualTo(createDto.getEmail());
        assertThat(result.getAddress()).as("address: Distinto").isEqualTo(createDto.getAddress());
        assertThat(result.getDescription()).as("description: Distintos").isEqualTo(createDto.getDescription());
    }

    @Test
    void testToEntityWhenIsNull() {
        //When
        Provider result = providerMapper.toEntity(null);

        //Then
        assertThat(result).as("Debe retornar null").isNull();
    }

    @Test
    void testUpdateEntityWhenIsModifyWithNewInfo() {
        //Give
        updateDto.setPhone("+569 222 222 22");
        updateDto.setEmail("Pro@correo.com");
        updateDto.setAddress("Santiago");
        updateDto.setDescription("Mejor Proveedor");

        //When
        providerMapper.updateEntity(provider, updateDto);

        //Then
        assertThat(provider.getPhone()).as("phone: No se modifico").isEqualTo(updateDto.getPhone());
        assertThat(provider.getEmail()).as("email: No se modifico").isEqualTo(updateDto.getEmail());
        assertThat(provider.getAddress()).as("address: No se modifico").isEqualTo(updateDto.getAddress());
        assertThat(provider.getDescription()).as("description: No se modifico").isEqualTo(updateDto.getDescription());
    }

    @Test
    void testUpdateEntityWhenIsModifyEmpty() {
        //Given
        updateDto.setPhone("");
        updateDto.setEmail("");
        updateDto.setAddress("");
        updateDto.setDescription("");

        //When
        providerMapper.updateEntity(provider, updateDto);

        //Then
        assertThat(provider.getPhone()).as("phone: No se modifico").isNull();
        assertThat(provider.getEmail()).as("email: No se modifico").isNull();
        assertThat(provider.getAddress()).as("address: No se modifico").isNull();
        assertThat(provider.getDescription()).as("description: No se modifico").isNull();
    }

    @Test
    void testUpdateEntityWhenIsNotModify() {
        //Given
        Provider sameProvider = new Provider();
        sameProvider.setPhone(provider.getPhone());
        sameProvider.setEmail(provider.getEmail());
        sameProvider.setAddress(provider.getAddress());
        sameProvider.setDescription(provider.getDescription());

        updateDto.setPhone(null);
        updateDto.setEmail(null);
        updateDto.setAddress(null);
        updateDto.setDescription(null);

        //When
        providerMapper.updateEntity(provider, updateDto);

        //Then
        assertThat(provider.getPhone()).as("phone: Modificado").isEqualTo(sameProvider.getPhone());
        assertThat(provider.getEmail()).as("email: Modificado").isEqualTo(sameProvider.getEmail());
        assertThat(provider.getAddress()).as("address: Modificado").isEqualTo(sameProvider.getAddress());
        assertThat(provider.getDescription()).as("description: Modificado").isEqualTo(sameProvider.getDescription());
    }

    @Test
    void testToResponseDtoWhenIsNotNull() {
        //When
        ProviderResponseDto result = providerMapper.toResponseDto(provider);

        //Then
        assertThat(result).as("No debe ser null").isNotNull();
        assertThat(result.getId()).as("ID: Distinto").isEqualTo(provider.getId());
        assertThat(result.getName()).as("name: Distinto").isEqualTo(provider.getName());
        assertThat(result.getPhone()).as("phone: Distinto").isEqualTo(provider.getPhone());
        assertThat(result.getEmail()).as("email: Distinto").isEqualTo(provider.getEmail());
        assertThat(result.getAddress()).as("address: Distinto").isEqualTo(provider.getAddress());
        assertThat(result.getCreatedAt()).as("createdAt: Distinto").isEqualTo(provider.getCreatedAt());
        assertThat(result.getDescription()).as("description: Distintos").isEqualTo(provider.getDescription());
    }

    @Test
    void testToResponseDtoWhenIsNull() {
        //When
        ProviderResponseDto result = providerMapper.toResponseDto(null);

        //Then
        assertThat(result).as("Debe retornar null").isNull();
    }
}