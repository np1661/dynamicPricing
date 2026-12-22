package com.Engine.dynamicPricing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Engine.dynamicPricing.entity.PricingRule;

public interface PricingRuleRepository extends JpaRepository<PricingRule, Long> {
	List<PricingRule> findByActiveTrueOrderByPriorityAsc();
}
