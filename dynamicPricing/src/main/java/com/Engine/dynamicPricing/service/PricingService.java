package com.Engine.dynamicPricing.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.Engine.dynamicPricing.dto.PricingContext;
import com.Engine.dynamicPricing.entity.DynamicPrice;
import com.Engine.dynamicPricing.entity.PricingRule;
import com.Engine.dynamicPricing.entity.Product;
import com.Engine.dynamicPricing.factory.PricingStrategyFactory;
import com.Engine.dynamicPricing.repository.DynamicPriceRepository;
import com.Engine.dynamicPricing.repository.PricingRuleRepository;
import com.Engine.dynamicPricing.repository.ProductRepository;
import com.Engine.dynamicPricing.strategy.PricingStrategy;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PricingService {
	private final ProductRepository productRepository;
    private final PricingRuleRepository ruleRepository;
    private final PricingStrategyFactory factory;
    private final DynamicPriceRepository dynamicPriceRepository;
    private static final Logger log = LoggerFactory.getLogger(PricingService.class);
    
    @Cacheable(value = "pricing", key = "#productId + '-' + #context.demand + '-' + #context.stock + '-' + #context.hour")
    public BigDecimal calculatePrice(Long productId, PricingContext context) {
    	
    	log.info("Calculating price for product {}", productId);
    	
    	Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        BigDecimal price = product.getBasePrice();
        List<PricingRule> rules =ruleRepository.findByActiveTrueOrderByPriorityAsc();

        for (PricingRule rule : rules) {
        	
            PricingStrategy strategy = factory.getStrategy(rule.getType().name());
            if (strategy == null) {
                throw new RuntimeException("No strategy found for " + rule.getType());
            }
            price = strategy.apply(price, rule, context);
            log.info("Applying rule: {}", rule.getType());
        }
        BigDecimal finalPrice = price;

     	DynamicPrice dp = new DynamicPrice();
     	dp.setProductId(productId);
     	dp.setFinalPrice(finalPrice);
     	dp.setTimestamp(LocalDateTime.now());

     	dynamicPriceRepository.save(dp);
     	return finalPrice;

    }
}
