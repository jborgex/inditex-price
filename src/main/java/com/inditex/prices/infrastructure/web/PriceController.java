package com.inditex.prices.infrastructure.web;

import com.inditex.prices.application.service.PriceService;
import com.inditex.prices.exception.CustomException;
import com.inditex.prices.infrastructure.mapping.PriceDtoMapper;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
@Validated
@RequiredArgsConstructor
@Slf4j
public class PriceController {

    private final PriceService priceService;
    private final PriceDtoMapper mapper;

    @GetMapping
    public ResponseEntity<PriceResponseDto> getPrice(
            @RequestParam("applicationDate")
            @NotNull()
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate,

            @RequestParam("productId")
            @NotNull()
            @Min(value = 1, message = "productId must be greater than or equal to 1") Long productId,

            @RequestParam("brandId")
            @NotNull()
            @Min(value = 1, message = "brandId must be greater than or equal to 1") Integer brandId) {

        log.info("GET /prices - applicationDate={}, productId={}, brandId={}", applicationDate, productId, brandId);

        return priceService.getApplicablePrice(applicationDate, productId, brandId)
                .map(mapper::toDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new CustomException("No price found for the given criteria.", HttpStatus.NOT_FOUND));
    }
}
