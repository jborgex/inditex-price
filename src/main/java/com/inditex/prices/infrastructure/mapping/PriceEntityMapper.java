package com.inditex.prices.infrastructure.mapping;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.infrastructure.persistence.entity.PriceEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PriceEntityMapper {
    Price toDomain(PriceEntity entity);

    PriceEntity toEntity(Price domain);
}
