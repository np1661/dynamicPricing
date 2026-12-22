package com.Engine.dynamicPricing.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.Engine.dynamicPricing.dto.PricingContext;
import com.Engine.dynamicPricing.entity.PricingRule;

@Component("TIME")
public class TimePricingStrategy implements PricingStrategy{
	
	@Override
    public BigDecimal apply(BigDecimal price, PricingRule rule, PricingContext context) {
        if (context.getHour() >= 18 && context.getHour() <= 22) {
            return price.add(rule.getValue());
        }
        return price;
    }
}
