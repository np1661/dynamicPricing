package com.Engine.dynamicPricing.strategy;

import java.math.BigDecimal;

import com.Engine.dynamicPricing.dto.PricingContext;
import com.Engine.dynamicPricing.entity.PricingRule;

public interface PricingStrategy {
    BigDecimal apply(BigDecimal currentPrice, PricingRule rule, PricingContext context);
}
