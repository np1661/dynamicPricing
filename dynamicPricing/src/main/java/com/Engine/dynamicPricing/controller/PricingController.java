package com.Engine.dynamicPricing.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Engine.dynamicPricing.dto.PricingContext;
import com.Engine.dynamicPricing.service.PricingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingController {
	private final PricingService pricingService;
	
	@GetMapping("/{productId}")
    public BigDecimal getPrice(@PathVariable Long productId, @RequestParam int demand, @RequestParam int stock,  @RequestParam int hour) {

        PricingContext context = PricingContext.builder()
                .demand(demand)
                .stock(stock)
                .hour(hour)
                .build();

        return pricingService.calculatePrice(productId, context);
    }
}
