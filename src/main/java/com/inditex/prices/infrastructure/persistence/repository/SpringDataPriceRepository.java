package com.inditex.prices.infrastructure.persistence.repository;

import com.inditex.prices.infrastructure.persistence.entity.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SpringDataPriceRepository extends JpaRepository<PriceEntity, Long> {

    @Query("""
              SELECT p FROM PriceEntity p
              WHERE p.productId = :productId
                AND p.brandId = :brandId
                AND :applicationDate BETWEEN p.startDate AND p.endDate
              ORDER BY p.priority DESC, p.startDate DESC, p.priceList DESC
            """)
    List<PriceEntity> findApplicablePrices(@Param("applicationDate") LocalDateTime applicationDate,
                                           @Param("productId") Long productId,
                                           @Param("brandId") Integer brandId);
}
