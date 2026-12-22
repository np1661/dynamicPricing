package com.Engine.dynamicPricing.controller;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Engine.dynamicPricing.entity.PricingRule;
import com.Engine.dynamicPricing.repository.PricingRuleRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/rules")
@RequiredArgsConstructor
public class PricingRuleController {
	private final PricingRuleRepository repository;
	
	@CacheEvict(value = "pricing", allEntries = true)
	@PostMapping
    public PricingRule create(@Valid @RequestBody PricingRule rule) {
        return repository.save(rule);
    }

    @GetMapping
    public List<PricingRule> getAll() {
        return repository.findAll();
    }
    
    @CacheEvict(value = "pricing", allEntries = true)
    @PutMapping("/{id}")
    public PricingRule update(@PathVariable Long id,@RequestBody PricingRule updatedRule) {
        PricingRule rule = repository.findById(id).orElseThrow(() -> new RuntimeException("Rule not found"));

        rule.setType(updatedRule.getType());
        rule.setValue(updatedRule.getValue());
        rule.setCondition(updatedRule.getCondition());
        rule.setPriority(updatedRule.getPriority());
        rule.setActive(updatedRule.isActive());
        return repository.save(rule);
    }
    
    @CacheEvict(value = "pricing", allEntries = true)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
