package com.inditex.prices.application.service;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.domain.port.PriceRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PriceServiceImpl implements PriceService {

    private final PriceRepositoryPort priceRepositoryPort;

    @Override
    public Optional<Price> getApplicablePrice(LocalDateTime applicationDate, Long productId, Integer brandId) {
        log.debug("Finding applicable price for date={}, productId={}, brandId={}", applicationDate, productId, brandId);
        return priceRepositoryPort.findApplicablePrices(applicationDate, productId, brandId)
                .stream()
                .findFirst();
    }
}
