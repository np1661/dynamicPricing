package com.Engine.dynamicPricing.entity;

import java.math.BigDecimal;

import com.Engine.dynamicPricing.enums.RuleType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class PricingRule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@NotNull
	@Enumerated(EnumType.STRING)
    private RuleType type;
	
	@NotNull
	@Positive
	private BigDecimal value;
	
	@Column(name = "rule_condition")
    private String condition;
	
	@Min(1)
    private int priority;
	
    private boolean active;
    
    @Version
    private int version;
}
