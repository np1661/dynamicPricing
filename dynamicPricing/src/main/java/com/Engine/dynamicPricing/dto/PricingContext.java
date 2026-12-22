package com.Engine.dynamicPricing.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PricingContext {
	private int demand;
    private int stock;
    private int hour;
}
