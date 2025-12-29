package com.rubio.ifix.buys.provider.controllers;

import com.rubio.ifix.buys.provider.dtos.ProviderCreateDto;
import com.rubio.ifix.buys.provider.dtos.ProviderResponseDto;
import com.rubio.ifix.buys.provider.dtos.ProviderUpdateDto;
import com.rubio.ifix.buys.provider.services.ProviderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/providers")
public class ProviderController {

    private final ProviderService service;

    @Autowired
    public ProviderController(ProviderService providerService) {
        this.service = providerService;
    }

    @GetMapping
    public ResponseEntity<List<ProviderResponseDto>> getAllProviders() {
        return ResponseEntity.ok(service.getAllProviders());
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProviderResponseDto>> findProvidersByName(@RequestParam @NotNull String name) {
        return ResponseEntity.ok(service.findProvidersByName(name));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProviderResponseDto> findProviderById(@PathVariable @NotNull Long id) {
        return ResponseEntity.ok(service.findProviderById(id));
    }

    @PostMapping()
    public ResponseEntity<ProviderResponseDto> createNewProvider(@RequestBody @Valid ProviderCreateDto providerCreateDto) {
        ProviderResponseDto providerResponse = service.createNewProvider(providerCreateDto);
        return new ResponseEntity<>(providerResponse, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProviderResponseDto> updateProvider(
            @PathVariable @NotNull Long id,
            @RequestBody @Valid ProviderUpdateDto providerUpdateDto) {

        ProviderResponseDto providerResponse = service.updateProvider(id, providerUpdateDto);
        return ResponseEntity.ok(providerResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvider(@PathVariable @NotNull Long id) {
        service.deleteProvider(id);
        return ResponseEntity.noContent().build();
    }

}
