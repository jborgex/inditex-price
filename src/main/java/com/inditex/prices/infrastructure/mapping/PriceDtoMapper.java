package com.inditex.prices.infrastructure.mapping;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.infrastructure.web.PriceResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PriceDtoMapper {
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "brandId", source = "brandId")
    @Mapping(target = "priceList", source = "priceList")
    @Mapping(target = "startDate", source = "startDate")
    @Mapping(target = "endDate", source = "endDate")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "curr", source = "curr")
    PriceResponseDto toDto(Price price);
}
