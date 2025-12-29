package com.rubio.ifix.buys.buy.controllers;

import com.rubio.ifix.buys.buy.dtos.BuyCreateDto;
import com.rubio.ifix.buys.buy.dtos.BuyResponseDto;
import com.rubio.ifix.buys.buy.dtos.BuyWithDetailsResponseDto;
import com.rubio.ifix.buys.buy.services.BuyService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Validated
@RestController
@RequestMapping("/buys")
public class BuyController {

    private final BuyService service;

    @Autowired
    public BuyController(BuyService buyService) {
        this.service = buyService;
    }

    @GetMapping
    public ResponseEntity<List<BuyResponseDto>> getAllBuys() {
        return ResponseEntity.ok(service.getAllBuys());
    }

    @GetMapping("/search")
    public ResponseEntity<List<BuyResponseDto>> findBuyByDate(@RequestParam @NotNull LocalDate createdAt) {
        return ResponseEntity.ok(service.findBuyByDate(createdAt));
    }

    @GetMapping("/deleted")
    public ResponseEntity<List<BuyResponseDto>> getAllBuysDeleted() {
        return ResponseEntity.ok(service.getAllBuysDeleted());
    }

    @GetMapping("/deleted/{id}")
    public ResponseEntity<BuyWithDetailsResponseDto> findBuyDeletedById(@PathVariable @NotNull Long id) {
        return ResponseEntity.ok(service.findBuyDeletedById(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BuyWithDetailsResponseDto> findBuyById(@PathVariable @NotNull Long id) {
        return ResponseEntity.ok(service.findBuyById(id));
    }

    @PostMapping
    public ResponseEntity<BuyWithDetailsResponseDto> createNewBuy(@RequestBody @Valid BuyCreateDto buyCreateDto) {
        BuyWithDetailsResponseDto responseDto = service.createNewBuy(buyCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuy(@PathVariable @NotNull Long id) {
        service.deleteBuy(id);
        return ResponseEntity.noContent().build();
    }
}
