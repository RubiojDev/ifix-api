package com.rubio.ifix.buys.provider.services;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.mappers.ProviderMapper;
import com.rubio.ifix.buys.provider.models.Provider;
import com.rubio.ifix.buys.provider.repositories.ProviderRepository;
import org.hibernate.sql.ast.tree.expression.Collation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.LIST;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProviderServiceImplTest {

    @Mock
    private ProviderRepository repository;

    @Mock
    private ProviderMapper mapper;

    @InjectMocks
    ProviderServiceImpl providerService;

    @BeforeEach
    void setUp() {

    }

    @Test
    void testGetAllProvidersWhenListIsNotEmpty() {
        //Given
        ProviderResponseDto responseDto = new ProviderResponseDto();

        List<Provider> providers = new ArrayList<>();
        providers.add(new Provider());
        providers.add(new Provider());

        when(repository.findAllByDeletedAtIsNullOrderByName())
                .thenReturn(providers);

        when(mapper.toResponseDto(any(Provider.class)))
                .thenReturn(responseDto);

        //When
        List<ProviderResponseDto> result = providerService.getAllProviders();

        //Then
        assertThat(result)
                .as("Debe devolver una lista de provedores mappeada")
                .isNotNull()
                .hasSize(providers.size())
                .allMatch(Objects::nonNull);

        verify(repository, times(1)).findAllByDeletedAtIsNullOrderByName();
        verify(mapper, times(providers.size())).toResponseDto(any(Provider.class));
    }

    @Test
    void testGetAllProvidersWhenListIsEmpty() {
        //Given
        List<Provider> providers = Collections.emptyList();

        when(repository.findAllByDeletedAtIsNullOrderByName())
                .thenReturn(providers);

        //When
        List<ProviderResponseDto> result = providerService.getAllProviders();

        //Then
        assertThat(result)
                .as("La lista debe estar vacia")
                .isNotNull()
                .isEmpty();

        verify(repository, times(1)).findAllByDeletedAtIsNullOrderByName();
        verify(mapper, never()).toResponseDto(any(Provider.class));
    }

    @Test
    void testFindProvidersByNameWhenListIsNotEmpty() {
        //Given
        String nameProvider = "Proveedor";
        ProviderResponseDto responseDto = new ProviderResponseDto();
        List<Provider> providers = new ArrayList<>();
        providers.add(new Provider());
        providers.add(new Provider());

        when(repository.findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(nameProvider))
                .thenReturn(providers);

        when(mapper.toResponseDto(any(Provider.class)))
                .thenReturn(responseDto);

        //When
        List<ProviderResponseDto> result = providerService.findProvidersByName(nameProvider);

        //Then
        assertThat(result).as("Debe devolver una lista de Proveedores mappeada")
                .isNotNull()
                .isNotEmpty()
                .hasSize(providers.size())
                .allMatch(Objects::nonNull);

        verify(repository, times(1)).findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(nameProvider);
        verify(mapper, times(providers.size())).toResponseDto(any(Provider.class));
    }

    @Test
    void testFindProvidersByNameWhenListIsEmpty() {
        //Given
        String nameProvider = "Proveedor";
        List<Provider> providers = Collections.emptyList();

        when(repository.findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(nameProvider))
                .thenReturn(providers);

        //When
        List<ProviderResponseDto> result = providerService.findProvidersByName(nameProvider);

        //Then
        assertThat(result).as("Debe devolver una lista vacia")
                .isNotNull()
                .isEmpty();

        verify(repository, times(1)).findAllByNameStartingWithIgnoreCaseAndDeletedAtIsNullOrderByName(nameProvider);
        verify(mapper, never()).toResponseDto(any(Provider.class));
    }

    @Test
    void testFindProviderByIdWhenNotExist() {
        //Given

        when(repository.findByIdAndDeletedAtIsNull(1L))
                .thenReturn(Optional.empty());

        //When
        Exception result = assertThrows(RuntimeException.class, () -> {
            providerService.findProviderById(1L);
        });

        //Then
        assertEquals("Proveedor no encontrado", result.getMessage());
        verify(repository, times(1)).findByIdAndDeletedAtIsNull(1L);
    }

    @Test
    void testFindProviderByIdWhenExist() {
        //Given
        Provider provider = new Provider();

        when(repository.findByIdAndDeletedAtIsNull(1L))
                .thenReturn(Optional.of(provider));

        when(mapper.toResponseDto(provider))
                .thenReturn(new ProviderResponseDto());

        //When
        ProviderResponseDto result = providerService.findProviderById(1L);

        //Ten
        assertThat(result).as("Debe retornar un Provider mappeado")
                .isNotNull();

        verify(repository, times(1)).findByIdAndDeletedAtIsNull(1L);
        verify(mapper, times(1)).toResponseDto(provider);
    }

    @Test
    void testCreateNewProviderWhenNameNotExist() {
        //Given
        Provider provider = new Provider();
        ProviderCreateDto createDto = new ProviderCreateDto();
        createDto.setName("Proveedor");
        ProviderResponseDto responseDto = new ProviderResponseDto();

        when(repository.findByNameIgnoreCaseAndDeletedAtIsNull("Proveedor"))
                .thenReturn(Optional.empty());

        when(mapper.toEntity(createDto))
                .thenReturn(provider);

        when(mapper.toResponseDto(provider))
                .thenReturn(responseDto);

        //When
        ProviderResponseDto result = providerService.createNewProvider(createDto);

        //Then
        assertThat(result).as("Debe devolver un Provider mappeado")
                .isNotNull();

        verify(repository, times(1)).findByNameIgnoreCaseAndDeletedAtIsNull("Proveedor");
        verify(repository, times(1)).save(provider);
        verify(mapper, times(1)).toEntity(createDto);
        verify(mapper, times(1)).toResponseDto(provider);
    }

    @Test
    void testCreateNewProviderWhenNameExist() {
        //Given
        Provider provider = new Provider();
        ProviderCreateDto createDto = new ProviderCreateDto();
        createDto.setName("Mi Proveedor");

        when(repository.findByNameIgnoreCaseAndDeletedAtIsNull("Mi Proveedor"))
                .thenReturn(Optional.of(provider));

        //When
        Exception result = assertThrows(RuntimeException.class, () -> {
            providerService.createNewProvider(createDto);
        });

        //Then
        assertEquals("Ya existe el proveedor Mi Proveedor", result.getMessage());

        verify(repository, times(1)).findByNameIgnoreCaseAndDeletedAtIsNull("Mi Proveedor");
        verify(repository, never()).save(provider);
        verify(mapper, never()).toEntity(createDto);
        verify(mapper, never()).toResponseDto(provider);
    }

    @Test
    void testUpdateProviderWhenIdNotExist() {
        //Given
        ProviderUpdateDto updateDto = new ProviderUpdateDto();
        Provider provider = new Provider();

        when(repository.findByIdAndDeletedAtIsNull(1L))
                .thenReturn(Optional.empty());

        //When
        Exception result = assertThrows(RuntimeException.class, () -> {
            providerService.updateProvider(1L, updateDto);
        });

        //Then
        assertEquals("Proveedor no encontrado", result.getMessage());

        verify(repository, times(1)).findByIdAndDeletedAtIsNull(1L);
        verify(repository, never()).save(provider);
        verify(mapper, never()).updateEntity(provider, updateDto);
        verify(mapper, never()).toResponseDto(provider);
    }

    @Test
    void testUpdateProviderWhenIdExist() {
        //Given
        ProviderUpdateDto updateDto = new ProviderUpdateDto();
        Provider provider = new Provider();

        when(repository.findByIdAndDeletedAtIsNull(1L))
                .thenReturn(Optional.of(provider));

        when(mapper.toResponseDto(provider))
                .thenReturn(new ProviderResponseDto());

        //When
        ProviderResponseDto result = providerService.updateProvider(1L, updateDto);

        //Then
        assertThat(result).as("Debe retornar un proveedor mappeado")
                        .isNotNull();


        verify(repository, times(1)).findByIdAndDeletedAtIsNull(1L);
        verify(repository, times(1)).save(provider);
        verify(mapper, times(1)).updateEntity(provider, updateDto);
        verify(mapper, times(1)).toResponseDto(provider);
    }

    @Test
    void testDeleteProviderWhenIdNotExist() {
        //Given
        when(repository.findByIdAndDeletedAtIsNull(1L))
                .thenReturn(Optional.empty());

        //When
        Exception result = assertThrows(RuntimeException.class, () -> {
            providerService.deleteProvider(1L);
        });

        //Then
        assertEquals("Proveedor no encontrado", result.getMessage());

        verify(repository, times(1)).findByIdAndDeletedAtIsNull(1L);
        verify(repository, never()).softDeleteById(LocalDateTime.now(), 1L);
    }

    @Test
    void testDeleteProviderWhenIdExist() {
        //Given
        Provider provider = new Provider();
        provider.setId(1L);

        when(repository.findByIdAndDeletedAtIsNull(provider.getId()))
                .thenReturn(Optional.of(provider));


        //When
        providerService.deleteProvider(provider.getId());

        //Then
        verify(repository, times(1)).findByIdAndDeletedAtIsNull(provider.getId());
        verify(repository, times(1)).softDeleteById(any(LocalDateTime.class), eq(provider.getId()));
    }
}