package com.Engine.dynamicPricing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Engine.dynamicPricing.entity.DynamicPrice;

public interface DynamicPriceRepository extends JpaRepository<DynamicPrice, Long> {
	
}
