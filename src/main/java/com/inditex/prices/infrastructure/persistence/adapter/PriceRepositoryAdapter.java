package com.inditex.prices.infrastructure.persistence.adapter;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.domain.port.PriceRepositoryPort;
import com.inditex.prices.infrastructure.mapping.PriceEntityMapper;
import com.inditex.prices.infrastructure.persistence.repository.SpringDataPriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PriceRepositoryAdapter implements PriceRepositoryPort {

    private final SpringDataPriceRepository springDataPriceRepository;
    private final PriceEntityMapper mapper;

    @Override
    public List<Price> findApplicablePrices(LocalDateTime applicationDate, Long productId, Integer brandId) {
        return springDataPriceRepository.findApplicablePrices(applicationDate, productId, brandId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
