package com.Engine.dynamicPricing.factory;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.Engine.dynamicPricing.strategy.PricingStrategy;

@Component
public class PricingStrategyFactory {
	private final Map<String, PricingStrategy> strategyMap;
	
	public PricingStrategyFactory(Map<String, PricingStrategy> strategyMap) {
        this.strategyMap = strategyMap;
    }

    public PricingStrategy getStrategy(String type) {
        return strategyMap.get(type);
    }
}
