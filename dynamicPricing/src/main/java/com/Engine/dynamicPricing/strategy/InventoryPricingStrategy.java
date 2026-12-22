package com.Engine.dynamicPricing.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.Engine.dynamicPricing.dto.PricingContext;
import com.Engine.dynamicPricing.entity.PricingRule;

@Component("INVENTORY")
public class InventoryPricingStrategy implements PricingStrategy{
	
	@Override
    public BigDecimal apply(BigDecimal price, PricingRule rule, PricingContext context) {
        if (context.getStock() < 10) {
            return price.multiply(rule.getValue());
        }
        return price;
    }
}
