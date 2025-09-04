package com.inditex.prices.application.service;

import com.inditex.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceService {
    Optional<Price> getApplicablePrice(LocalDateTime applicationDate, Long productId, Integer brandId);
}
